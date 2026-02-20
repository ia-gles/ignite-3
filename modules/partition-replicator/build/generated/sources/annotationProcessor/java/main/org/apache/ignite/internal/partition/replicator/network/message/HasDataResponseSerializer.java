package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HasDataResponseSerializer implements MessageSerializer<HasDataResponse> {
    public static final HasDataResponseSerializer INSTANCE;

    static {
        INSTANCE = new HasDataResponseSerializer();
    }

    private HasDataResponseSerializer() {
    }

    @Override
    public boolean writeMessage(HasDataResponse msg, MessageWriter writer) throws
            MessageMappingException {
        HasDataResponseImpl message = (HasDataResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("presenceString", message.presenceString());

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
