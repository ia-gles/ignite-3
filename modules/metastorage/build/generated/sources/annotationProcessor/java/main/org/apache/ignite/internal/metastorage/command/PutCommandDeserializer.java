package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class PutCommandDeserializer implements MessageDeserializer<PutCommand> {
    private final PutCommandBuilder msg;

    PutCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.putCommand();
    }

    @Override
    public Class<PutCommand> klass() {
        return PutCommand.class;
    }

    @Override
    public PutCommand getMessage() {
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
                ByteBuffer tmp = reader.readByteBuffer("key");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.key(tmp);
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
                ByteBuffer tmp = reader.readByteBuffer("value");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.value(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(PutCommand.class);
    }
}
