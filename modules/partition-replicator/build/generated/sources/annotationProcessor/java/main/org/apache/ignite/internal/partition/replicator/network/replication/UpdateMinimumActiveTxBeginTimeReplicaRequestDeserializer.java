package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class UpdateMinimumActiveTxBeginTimeReplicaRequestDeserializer implements MessageDeserializer<UpdateMinimumActiveTxBeginTimeReplicaRequest> {
    private final UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder msg;

    UpdateMinimumActiveTxBeginTimeReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.updateMinimumActiveTxBeginTimeReplicaRequest();
    }

    @Override
    public Class<UpdateMinimumActiveTxBeginTimeReplicaRequest> klass() {
        return UpdateMinimumActiveTxBeginTimeReplicaRequest.class;
    }

    @Override
    public UpdateMinimumActiveTxBeginTimeReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(UpdateMinimumActiveTxBeginTimeReplicaRequest.class);
    }
}
