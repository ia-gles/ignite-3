package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer implements MessageSerializer<UpdateMinimumActiveTxBeginTimeReplicaRequest> {
    public static final UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer();
    }

    private UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(UpdateMinimumActiveTxBeginTimeReplicaRequest msg,
            MessageWriter writer) throws MessageMappingException {
        UpdateMinimumActiveTxBeginTimeReplicaRequestImpl message = (UpdateMinimumActiveTxBeginTimeReplicaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("timestamp", message.timestamp());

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
