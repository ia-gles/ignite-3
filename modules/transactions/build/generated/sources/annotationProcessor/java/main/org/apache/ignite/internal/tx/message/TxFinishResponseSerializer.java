package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TxFinishResponseSerializer implements MessageSerializer<TxFinishResponse> {
    public static final TxFinishResponseSerializer INSTANCE;

    static {
        INSTANCE = new TxFinishResponseSerializer();
    }

    private TxFinishResponseSerializer() {
    }

    @Override
    public boolean writeMessage(TxFinishResponse msg, MessageWriter writer) throws
            MessageMappingException {
        TxFinishResponseImpl message = (TxFinishResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("errorMessage", message.errorMessage());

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
