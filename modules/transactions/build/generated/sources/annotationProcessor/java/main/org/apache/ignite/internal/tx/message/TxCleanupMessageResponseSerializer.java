package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxCleanupMessageResponseSerializer implements MessageSerializer<TxCleanupMessageResponse> {
    public static final TxCleanupMessageResponseSerializer INSTANCE;

    static {
        INSTANCE = new TxCleanupMessageResponseSerializer();
    }

    private TxCleanupMessageResponseSerializer() {
    }

    @Override
    public boolean writeMessage(TxCleanupMessageResponse msg, MessageWriter writer) throws
            MessageMappingException {
        TxCleanupMessageResponseImpl message = (TxCleanupMessageResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("result", message.result());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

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
