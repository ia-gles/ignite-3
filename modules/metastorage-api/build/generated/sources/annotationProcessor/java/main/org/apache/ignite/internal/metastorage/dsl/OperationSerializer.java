package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class OperationSerializer implements MessageSerializer<Operation> {
    public static final OperationSerializer INSTANCE;

    static {
        INSTANCE = new OperationSerializer();
    }

    private OperationSerializer() {
    }

    @Override
    public boolean writeMessage(Operation msg, MessageWriter writer) throws
            MessageMappingException {
        OperationImpl message = (OperationImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("key", message.key());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                int idShifted = message.type() == null ? 0 : message.type().id() + 1;
                        boolean written = writer.writeInt("type", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeByteBuffer("value", message.value());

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
