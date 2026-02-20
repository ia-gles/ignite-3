package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class TxFinishReplicaRequestDeserializer implements MessageDeserializer<TxFinishReplicaRequest> {
    private final TxFinishReplicaRequestBuilder msg;

    TxFinishReplicaRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txFinishReplicaRequest();
    }

    @Override
    public Class<TxFinishReplicaRequest> klass() {
        return TxFinishReplicaRequest.class;
    }

    @Override
    public TxFinishReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("commit");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commit(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("commitTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> tmp = reader.readMap("groups", MessageCollectionItemType.MSG, MessageCollectionItemType.MSG, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groups(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxFinishReplicaRequest.class);
    }
}
