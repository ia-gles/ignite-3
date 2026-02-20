package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class QueryStartResponseSerializer implements MessageSerializer<QueryStartResponse> {
    public static final QueryStartResponseSerializer INSTANCE;

    static {
        INSTANCE = new QueryStartResponseSerializer();
    }

    private QueryStartResponseSerializer() {
    }

    @Override
    public boolean writeMessage(QueryStartResponse msg, MessageWriter writer) throws
            MessageMappingException {
        QueryStartResponseImpl message = (QueryStartResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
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
                boolean written = writer.writeUuid("queryId", message.queryId());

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
