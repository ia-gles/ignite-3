package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class PrimaryReplicaChangeCommandSerializer implements MessageSerializer<PrimaryReplicaChangeCommand> {
    public static final PrimaryReplicaChangeCommandSerializer INSTANCE;

    static {
        INSTANCE = new PrimaryReplicaChangeCommandSerializer();
    }

    private PrimaryReplicaChangeCommandSerializer() {
    }

    @Override
    public boolean writeMessage(PrimaryReplicaChangeCommand msg, MessageWriter writer) throws
            MessageMappingException {
        PrimaryReplicaChangeCommandImpl message = (PrimaryReplicaChangeCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("leaseStartTime", message.leaseStartTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeUuid("primaryReplicaNodeId", message.primaryReplicaNodeId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("primaryReplicaNodeName", message.primaryReplicaNodeName());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
