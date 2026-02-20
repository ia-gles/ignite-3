package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxStateCoordinatorRequestSerializer implements MessageSerializer<TxStateCoordinatorRequest> {
    public static final TxStateCoordinatorRequestSerializer INSTANCE;

    static {
        INSTANCE = new TxStateCoordinatorRequestSerializer();
    }

    private TxStateCoordinatorRequestSerializer() {
    }

    @Override
    public boolean writeMessage(TxStateCoordinatorRequest msg, MessageWriter writer) throws
            MessageMappingException {
        TxStateCoordinatorRequestImpl message = (TxStateCoordinatorRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("readTimestamp", message.readTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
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
