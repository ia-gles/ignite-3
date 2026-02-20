package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ChangePeersAndLearnersAsyncReplicaRequestDeserializer implements MessageDeserializer<ChangePeersAndLearnersAsyncReplicaRequest> {
    private final ChangePeersAndLearnersAsyncReplicaRequestBuilder msg;

    ChangePeersAndLearnersAsyncReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.changePeersAndLearnersAsyncReplicaRequest();
    }

    @Override
    public Class<ChangePeersAndLearnersAsyncReplicaRequest> klass() {
        return ChangePeersAndLearnersAsyncReplicaRequest.class;
    }

    @Override
    public ChangePeersAndLearnersAsyncReplicaRequest getMessage() {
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
                byte[] tmp = reader.readByteArray("pendingAssignments");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.pendingAssignments(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ChangePeersAndLearnersAsyncReplicaRequest.class);
    }
}
