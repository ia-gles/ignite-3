package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class QueryBatchRequestMessageDeserializer implements MessageDeserializer<QueryBatchRequestMessage> {
    private final QueryBatchRequestMessageBuilder msg;

    QueryBatchRequestMessageDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.queryBatchRequestMessage();
    }

    @Override
    public Class<QueryBatchRequestMessage> klass() {
        return QueryBatchRequestMessage.class;
    }

    @Override
    public QueryBatchRequestMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("amountOfBatches");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.amountOfBatches(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("exchangeId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.exchangeId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                int tmp = reader.readInt("executionToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.executionToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                long tmp = reader.readLong("fragmentId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.fragmentId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                byte[] tmp = reader.readByteArray("sharedStateByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.sharedStateByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(QueryBatchRequestMessage.class);
    }
}
