package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class VacuumTxStateReplicaRequestSerializer implements MessageSerializer<VacuumTxStateReplicaRequest> {
    public static final VacuumTxStateReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new VacuumTxStateReplicaRequestSerializer();
    }

    private VacuumTxStateReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(VacuumTxStateReplicaRequest msg, MessageWriter writer) throws
            MessageMappingException {
        VacuumTxStateReplicaRequestImpl message = (VacuumTxStateReplicaRequestImpl) msg;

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
                boolean written = writer.writeSet("transactionIds", message.transactionIds(), MessageCollectionItemType.UUID);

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
