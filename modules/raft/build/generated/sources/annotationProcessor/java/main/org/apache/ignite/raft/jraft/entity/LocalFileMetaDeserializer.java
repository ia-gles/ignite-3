package org.apache.ignite.raft.jraft.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class LocalFileMetaDeserializer implements MessageDeserializer<LocalFileMetaOutter.LocalFileMeta> {
    private final LocalFileMetaBuilder msg;

    LocalFileMetaDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.localFileMeta();
    }

    @Override
    public Class<LocalFileMetaOutter.LocalFileMeta> klass() {
        return LocalFileMetaOutter.LocalFileMeta.class;
    }

    @Override
    public LocalFileMetaOutter.LocalFileMeta getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("checksum");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.checksum(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("sourceNumber");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.sourceNumber(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                byte[] tmp = reader.readByteArray("userMeta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.userMeta(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalFileMetaOutter.LocalFileMeta.class);
    }
}
