package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxMetaMessageSerializer implements MessageSerializer<TxMetaMessage> {
    public static final TxMetaMessageSerializer INSTANCE;

    static {
        INSTANCE = new TxMetaMessageSerializer();
    }

    private TxMetaMessageSerializer() {
    }

    @Override
    public boolean writeMessage(TxMetaMessage msg, MessageWriter writer) throws
            MessageMappingException {
        TxMetaMessageImpl message = (TxMetaMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("commitTimestamp", message.commitTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeList("enlistedPartitions", message.enlistedPartitions(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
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
