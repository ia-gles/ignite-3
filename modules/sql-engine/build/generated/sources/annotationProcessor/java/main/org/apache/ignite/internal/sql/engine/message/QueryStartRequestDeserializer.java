package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class QueryStartRequestDeserializer implements MessageDeserializer<QueryStartRequest> {
    private final QueryStartRequestBuilder msg;

    QueryStartRequestDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.queryStartRequest();
    }

    @Override
    public Class<QueryStartRequest> klass() {
        return QueryStartRequest.class;
    }

    @Override
    public QueryStartRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("catalogVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.catalogVersion(tmp);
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
                byte[] tmp = reader.readByteArray("fragmentDescriptionByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.fragmentDescriptionByteArray(tmp);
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
                HybridTimestamp tmp = reader.readHybridTimestamp("operationTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.operationTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                byte[] tmp = reader.readByteArray("parametersByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.parametersByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                String tmp = reader.readString("root");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.root(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                String tmp = reader.readString("timeZoneId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timeZoneId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 10: {
                byte[] tmp = reader.readByteArray("txAttributesByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txAttributesByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 11: {
                String tmp = reader.readString("username");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.username(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(QueryStartRequest.class);
    }
}
