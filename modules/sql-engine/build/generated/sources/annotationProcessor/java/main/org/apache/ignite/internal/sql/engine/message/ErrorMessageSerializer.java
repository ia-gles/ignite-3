package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ErrorMessageSerializer implements MessageSerializer<ErrorMessage> {
    public static final ErrorMessageSerializer INSTANCE;

    static {
        INSTANCE = new ErrorMessageSerializer();
    }

    private ErrorMessageSerializer() {
    }

    @Override
    public boolean writeMessage(ErrorMessage msg, MessageWriter writer) throws
            MessageMappingException {
        ErrorMessageImpl message = (ErrorMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 6)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("code", message.code());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("executionToken", message.executionToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeLong("fragmentId", message.fragmentId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeString("message", message.message());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeUuid("queryId", message.queryId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeUuid("traceId", message.traceId());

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
