package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class UpdateCommandSerializer implements MessageSerializer<UpdateCommand> {
    public static final UpdateCommandSerializer INSTANCE;

    static {
        INSTANCE = new UpdateCommandSerializer();
    }

    private UpdateCommandSerializer() {
    }

    @Override
    public boolean writeMessage(UpdateCommand msg, MessageWriter writer) throws
            MessageMappingException {
        UpdateCommandImpl message = (UpdateCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 9)) {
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
                boolean written = writer.writeMessage("tablePartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 7: {
                boolean written = writer.writeUuid("txCoordinatorId", message.txCoordinatorId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 8: {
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
