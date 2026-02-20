package org.apache.ignite.raft.jraft.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class FileDeserializer implements MessageDeserializer<LocalStorageOutter.LocalSnapshotPbMeta.File> {
    private final FileBuilder msg;

    FileDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.file();
    }

    @Override
    public Class<LocalStorageOutter.LocalSnapshotPbMeta.File> klass() {
        return LocalStorageOutter.LocalSnapshotPbMeta.File.class;
    }

    @Override
    public LocalStorageOutter.LocalSnapshotPbMeta.File getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                LocalFileMetaOutter.LocalFileMeta tmp = reader.readMessage("meta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.meta(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("name");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.name(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalStorageOutter.LocalSnapshotPbMeta.File.class);
    }
}
