package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ReplicaSafeTimeSyncRequestDeserializer implements MessageDeserializer<ReplicaSafeTimeSyncRequest> {
    private final ReplicaSafeTimeSyncRequestBuilder msg;

    ReplicaSafeTimeSyncRequestDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.replicaSafeTimeSyncRequest();
    }

    @Override
    public Class<ReplicaSafeTimeSyncRequest> klass() {
        return ReplicaSafeTimeSyncRequest.class;
    }

    @Override
    public ReplicaSafeTimeSyncRequest getMessage() {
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

        return reader.afterMessageRead(ReplicaSafeTimeSyncRequest.class);
    }
}
