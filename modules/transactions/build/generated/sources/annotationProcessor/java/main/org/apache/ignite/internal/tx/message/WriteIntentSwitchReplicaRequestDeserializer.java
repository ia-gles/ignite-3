package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class WriteIntentSwitchReplicaRequestDeserializer implements MessageDeserializer<WriteIntentSwitchReplicaRequest> {
    private final WriteIntentSwitchReplicaRequestBuilder msg;

    WriteIntentSwitchReplicaRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.writeIntentSwitchReplicaRequest();
    }

    @Override
    public Class<WriteIntentSwitchReplicaRequest> klass() {
        return WriteIntentSwitchReplicaRequest.class;
    }

    @Override
    public WriteIntentSwitchReplicaRequest getMessage() {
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
                HybridTimestamp tmp = reader.readHybridTimestamp("commitTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Set<Integer> tmp = reader.readSet("tableIds", MessageCollectionItemType.INT);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableIds(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(WriteIntentSwitchReplicaRequest.class);
    }
}
