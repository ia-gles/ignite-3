package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class PrimaryReplicaChangeCommandDeserializer implements MessageDeserializer<PrimaryReplicaChangeCommand> {
    private final PrimaryReplicaChangeCommandBuilder msg;

    PrimaryReplicaChangeCommandDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.primaryReplicaChangeCommand();
    }

    @Override
    public Class<PrimaryReplicaChangeCommand> klass() {
        return PrimaryReplicaChangeCommand.class;
    }

    @Override
    public PrimaryReplicaChangeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("leaseStartTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaseStartTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("primaryReplicaNodeId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryReplicaNodeId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("primaryReplicaNodeName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryReplicaNodeName(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(PrimaryReplicaChangeCommand.class);
    }
}
