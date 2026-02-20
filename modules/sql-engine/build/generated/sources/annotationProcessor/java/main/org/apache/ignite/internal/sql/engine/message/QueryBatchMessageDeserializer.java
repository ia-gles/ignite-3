package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryTupleMessage;

class QueryBatchMessageDeserializer implements MessageDeserializer<QueryBatchMessage> {
    private final QueryBatchMessageBuilder msg;

    QueryBatchMessageDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.queryBatchMessage();
    }

    @Override
    public Class<QueryBatchMessage> klass() {
        return QueryBatchMessage.class;
    }

    @Override
    public QueryBatchMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("batchId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.batchId(tmp);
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
                boolean tmp = reader.readBoolean("last");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.last(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                List<BinaryTupleMessage> tmp = reader.readList("rows", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rows(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(QueryBatchMessage.class);
    }
}
