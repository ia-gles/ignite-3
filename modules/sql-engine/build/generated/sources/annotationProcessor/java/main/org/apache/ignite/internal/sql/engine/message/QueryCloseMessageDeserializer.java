package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class QueryCloseMessageDeserializer implements MessageDeserializer<QueryCloseMessage> {
    private final QueryCloseMessageBuilder msg;

    QueryCloseMessageDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.queryCloseMessage();
    }

    @Override
    public Class<QueryCloseMessage> klass() {
        return QueryCloseMessage.class;
    }

    @Override
    public QueryCloseMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("executionToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.executionToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(QueryCloseMessage.class);
    }
}
