package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class UpdateCommandV2Serializer implements MessageSerializer<UpdateCommandV2> {
    public static final UpdateCommandV2Serializer INSTANCE;

    static {
        INSTANCE = new UpdateCommandV2Serializer();
    }

    private UpdateCommandV2Serializer() {
    }

    @Override
    public boolean writeMessage(UpdateCommandV2 msg, MessageWriter writer) throws
            MessageMappingException {
        UpdateCommandV2Impl message = (UpdateCommandV2Impl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 10)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("full", message.full());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeBoxedLong("leaseStartTime", message.leaseStartTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeMessage("messageRowToUpdate", message.messageRowToUpdate());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeUuid("rowUuid", message.rowUuid());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeHybridTimestamp("safeTime", message.safeTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 7: {
                boolean written = writer.writeMessage("tablePartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 8: {
                boolean written = writer.writeUuid("txCoordinatorId", message.txCoordinatorId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 9: {
                boolean written = writer.writeUuid("txId", message.txId());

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
