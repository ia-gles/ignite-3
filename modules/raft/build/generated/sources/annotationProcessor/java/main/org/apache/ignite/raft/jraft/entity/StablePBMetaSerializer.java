package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StablePBMetaSerializer implements MessageSerializer<LocalStorageOutter.StablePBMeta> {
    public static final StablePBMetaSerializer INSTANCE;

    static {
        INSTANCE = new StablePBMetaSerializer();
    }

    private StablePBMetaSerializer() {
    }

    @Override
    public boolean writeMessage(LocalStorageOutter.StablePBMeta msg, MessageWriter writer) throws
            MessageMappingException {
        StablePBMetaImpl message = (StablePBMetaImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("term", message.term());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("votedFor", message.votedFor());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
