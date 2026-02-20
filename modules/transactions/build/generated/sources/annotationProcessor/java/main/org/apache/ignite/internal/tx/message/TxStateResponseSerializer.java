package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxStateResponseSerializer implements MessageSerializer<TxStateResponse> {
    public static final TxStateResponseSerializer INSTANCE;

    static {
        INSTANCE = new TxStateResponseSerializer();
    }

    private TxStateResponseSerializer() {
    }

    @Override
    public boolean writeMessage(TxStateResponse msg, MessageWriter writer) throws
            MessageMappingException {
        TxStateResponseImpl message = (TxStateResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("txStateMeta", message.txStateMeta());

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
