package org.apache.ignite.raft.jraft.entity;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class LocalSnapshotPbMetaDeserializer implements MessageDeserializer<LocalStorageOutter.LocalSnapshotPbMeta> {
    private final LocalSnapshotPbMetaBuilder msg;

    LocalSnapshotPbMetaDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.localSnapshotPbMeta();
    }

    @Override
    public Class<LocalStorageOutter.LocalSnapshotPbMeta> klass() {
        return LocalStorageOutter.LocalSnapshotPbMeta.class;
    }

    @Override
    public LocalStorageOutter.LocalSnapshotPbMeta getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<LocalStorageOutter.LocalSnapshotPbMeta.File> tmp = reader.readList("filesList", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.filesList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                RaftOutter.SnapshotMeta tmp = reader.readMessage("meta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.meta(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalStorageOutter.LocalSnapshotPbMeta.class);
    }
}
