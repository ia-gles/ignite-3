package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxCleanupRecoveryRequestSerializer implements MessageSerializer<TxCleanupRecoveryRequest> {
    public static final TxCleanupRecoveryRequestSerializer INSTANCE;

    static {
        INSTANCE = new TxCleanupRecoveryRequestSerializer();
    }

    private TxCleanupRecoveryRequestSerializer() {
    }

    @Override
    public boolean writeMessage(TxCleanupRecoveryRequest msg, MessageWriter writer) throws
            MessageMappingException {
        TxCleanupRecoveryRequestImpl message = (TxCleanupRecoveryRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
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
        }

        return true;
    }
}
