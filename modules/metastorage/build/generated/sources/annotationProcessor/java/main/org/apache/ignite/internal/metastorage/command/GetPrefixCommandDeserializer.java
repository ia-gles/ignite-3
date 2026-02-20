package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetPrefixCommandDeserializer implements MessageDeserializer<GetPrefixCommand> {
    private final GetPrefixCommandBuilder msg;

    GetPrefixCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getPrefixCommand();
    }

    @Override
    public Class<GetPrefixCommand> klass() {
        return GetPrefixCommand.class;
    }

    @Override
    public GetPrefixCommand getMessage() {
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
                ByteBuffer tmp = reader.readByteBuffer("prefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.prefix(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                byte[] tmp = reader.readByteArray("previousKey");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.previousKey(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                long tmp = reader.readLong("revUpperBound");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.revUpperBound(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(GetPrefixCommand.class);
    }
}
