package org.apache.ignite.internal.index.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer implements MessageSerializer<IsNodeFinishedRwTransactionsStartedBeforeRequest> {
    public static final IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer INSTANCE;

    static {
        INSTANCE = new IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer();
    }

    private IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer() {
    }

    @Override
    public boolean writeMessage(IsNodeFinishedRwTransactionsStartedBeforeRequest msg,
            MessageWriter writer) throws MessageMappingException {
        IsNodeFinishedRwTransactionsStartedBeforeRequestImpl message = (IsNodeFinishedRwTransactionsStartedBeforeRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("targetCatalogVersion", message.targetCatalogVersion());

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
