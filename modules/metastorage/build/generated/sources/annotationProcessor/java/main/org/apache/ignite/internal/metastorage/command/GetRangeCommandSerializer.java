package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetRangeCommandSerializer implements MessageSerializer<GetRangeCommand> {
    public static final GetRangeCommandSerializer INSTANCE;

    static {
        INSTANCE = new GetRangeCommandSerializer();
    }

    private GetRangeCommandSerializer() {
    }

    @Override
    public boolean writeMessage(GetRangeCommand msg, MessageWriter writer) throws
            MessageMappingException {
        GetRangeCommandImpl message = (GetRangeCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 6)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("batchSize", message.batchSize());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoolean("includeTombstones", message.includeTombstones());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeByteBuffer("keyFrom", message.keyFrom());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeByteBuffer("keyTo", message.keyTo());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeByteArray("previousKey", message.previousKey());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeLong("revUpperBound", message.revUpperBound());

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
