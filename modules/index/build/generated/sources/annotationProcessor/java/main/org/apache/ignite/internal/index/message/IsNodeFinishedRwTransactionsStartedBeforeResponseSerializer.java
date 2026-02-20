package org.apache.ignite.internal.index.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer implements MessageSerializer<IsNodeFinishedRwTransactionsStartedBeforeResponse> {
    public static final IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer INSTANCE;

    static {
        INSTANCE = new IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer();
    }

    private IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer() {
    }

    @Override
    public boolean writeMessage(IsNodeFinishedRwTransactionsStartedBeforeResponse msg,
            MessageWriter writer) throws MessageMappingException {
        IsNodeFinishedRwTransactionsStartedBeforeResponseImpl message = (IsNodeFinishedRwTransactionsStartedBeforeResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("finished", message.finished());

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
