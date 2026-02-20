package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class FinishTxCommandV1Serializer implements MessageSerializer<FinishTxCommandV1> {
    public static final FinishTxCommandV1Serializer INSTANCE;

    static {
        INSTANCE = new FinishTxCommandV1Serializer();
    }

    private FinishTxCommandV1Serializer() {
    }

    @Override
    public boolean writeMessage(FinishTxCommandV1 msg, MessageWriter writer) throws
            MessageMappingException {
        FinishTxCommandV1Impl message = (FinishTxCommandV1Impl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 7)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("commit", message.commit());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("commitTimestamp", message.commitTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeBoolean("full", message.full());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeList("partitionIds", message.partitionIds(), MessageCollectionItemType.MSG);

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
