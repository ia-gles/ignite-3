package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CancelOperationResponseSerializer implements MessageSerializer<CancelOperationResponse> {
    public static final CancelOperationResponseSerializer INSTANCE;

    static {
        INSTANCE = new CancelOperationResponseSerializer();
    }

    private CancelOperationResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CancelOperationResponse msg, MessageWriter writer) throws
            MessageMappingException {
        CancelOperationResponseImpl message = (CancelOperationResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("errorByteArray", message.errorByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoxedBoolean("result", message.result());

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
