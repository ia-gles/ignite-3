package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class VacuumTxStateReplicaRequestDeserializer implements MessageDeserializer<VacuumTxStateReplicaRequest> {
    private final VacuumTxStateReplicaRequestBuilder msg;

    VacuumTxStateReplicaRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.vacuumTxStateReplicaRequest();
    }

    @Override
    public Class<VacuumTxStateReplicaRequest> klass() {
        return VacuumTxStateReplicaRequest.class;
    }

    @Override
    public VacuumTxStateReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Set<UUID> tmp = reader.readSet("transactionIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.transactionIds(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(VacuumTxStateReplicaRequest.class);
    }
}
