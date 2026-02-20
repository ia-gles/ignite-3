package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class QueryCloseMessageSerializer implements MessageSerializer<QueryCloseMessage> {
    public static final QueryCloseMessageSerializer INSTANCE;

    static {
        INSTANCE = new QueryCloseMessageSerializer();
    }

    private QueryCloseMessageSerializer() {
    }

    @Override
    public boolean writeMessage(QueryCloseMessage msg, MessageWriter writer) throws
            MessageMappingException {
        QueryCloseMessageImpl message = (QueryCloseMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("executionToken", message.executionToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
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
