package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ChangePeersAndLearnersAsyncReplicaRequestSerializer implements MessageSerializer<ChangePeersAndLearnersAsyncReplicaRequest> {
    public static final ChangePeersAndLearnersAsyncReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new ChangePeersAndLearnersAsyncReplicaRequestSerializer();
    }

    private ChangePeersAndLearnersAsyncReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ChangePeersAndLearnersAsyncReplicaRequest msg, MessageWriter writer)
            throws MessageMappingException {
        ChangePeersAndLearnersAsyncReplicaRequestImpl message = (ChangePeersAndLearnersAsyncReplicaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoxedLong("enlistmentConsistencyToken", message.enlistmentConsistencyToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeByteArray("pendingAssignments", message.pendingAssignments());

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
