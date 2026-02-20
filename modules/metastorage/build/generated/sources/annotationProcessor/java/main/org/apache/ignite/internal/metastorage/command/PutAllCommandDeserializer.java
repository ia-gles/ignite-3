package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class PutAllCommandDeserializer implements MessageDeserializer<PutAllCommand> {
    private final PutAllCommandBuilder msg;

    PutAllCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.putAllCommand();
    }

    @Override
    public Class<PutAllCommand> klass() {
        return PutAllCommand.class;
    }

    @Override
    public PutAllCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                List<ByteBuffer> tmp = reader.readList("keys", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.keys(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                List<ByteBuffer> tmp = reader.readList("values", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.values(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(PutAllCommand.class);
    }
}
