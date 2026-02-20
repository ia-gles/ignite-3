package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class AwaitReplicaRequestDeserializer implements MessageDeserializer<AwaitReplicaRequest> {
    private final AwaitReplicaRequestBuilder msg;

    AwaitReplicaRequestDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.awaitReplicaRequest();
    }

    @Override
    public Class<AwaitReplicaRequest> klass() {
        return AwaitReplicaRequest.class;
    }

    @Override
    public AwaitReplicaRequest getMessage() {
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
        }

        return reader.afterMessageRead(AwaitReplicaRequest.class);
    }
}
