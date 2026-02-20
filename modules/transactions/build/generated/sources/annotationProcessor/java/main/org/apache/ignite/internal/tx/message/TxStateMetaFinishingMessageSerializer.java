package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxStateMetaFinishingMessageSerializer implements MessageSerializer<TxStateMetaFinishingMessage> {
    public static final TxStateMetaFinishingMessageSerializer INSTANCE;

    static {
        INSTANCE = new TxStateMetaFinishingMessageSerializer();
    }

    private TxStateMetaFinishingMessageSerializer() {
    }

    @Override
    public boolean writeMessage(TxStateMetaFinishingMessage msg, MessageWriter writer) throws
            MessageMappingException {
        TxStateMetaFinishingMessageImpl message = (TxStateMetaFinishingMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 7)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoxedLong("cleanupCompletionTimestamp", message.cleanupCompletionTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("commitPartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeHybridTimestamp("commitTimestamp", message.commitTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeBoxedLong("initialVacuumObservationTimestamp", message.initialVacuumObservationTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeBoxedBoolean("isFinishedDueToTimeout", message.isFinishedDueToTimeout());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeUuid("txCoordinatorId", message.txCoordinatorId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                int idShifted = message.txState() == null ? 0 : message.txState().id() + 1;
                        boolean written = writer.writeInt("txState", idShifted);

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
