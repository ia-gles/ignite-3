package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class QueryStartResponseDeserializer implements MessageDeserializer<QueryStartResponse> {
    private final QueryStartResponseBuilder msg;

    QueryStartResponseDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.queryStartResponse();
    }

    @Override
    public Class<QueryStartResponse> klass() {
        return QueryStartResponse.class;
    }

    @Override
    public QueryStartResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("errorByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("executionToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.executionToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("fragmentId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.fragmentId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(QueryStartResponse.class);
    }
}
