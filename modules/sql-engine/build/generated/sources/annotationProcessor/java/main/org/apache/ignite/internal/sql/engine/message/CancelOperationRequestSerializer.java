package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CancelOperationRequestSerializer implements MessageSerializer<CancelOperationRequest> {
    public static final CancelOperationRequestSerializer INSTANCE;

    static {
        INSTANCE = new CancelOperationRequestSerializer();
    }

    private CancelOperationRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CancelOperationRequest msg, MessageWriter writer) throws
            MessageMappingException {
        CancelOperationRequestImpl message = (CancelOperationRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("operationId", message.operationId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("typeId", message.typeId());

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
