package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetRangeCommandDeserializer implements MessageDeserializer<GetRangeCommand> {
    private final GetRangeCommandBuilder msg;

    GetRangeCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getRangeCommand();
    }

    @Override
    public Class<GetRangeCommand> klass() {
        return GetRangeCommand.class;
    }

    @Override
    public GetRangeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("batchSize");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.batchSize(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                boolean tmp = reader.readBoolean("includeTombstones");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.includeTombstones(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                ByteBuffer tmp = reader.readByteBuffer("keyFrom");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.keyFrom(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                ByteBuffer tmp = reader.readByteBuffer("keyTo");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.keyTo(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                byte[] tmp = reader.readByteArray("previousKey");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.previousKey(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                long tmp = reader.readLong("revUpperBound");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.revUpperBound(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(GetRangeCommand.class);
    }
}
