package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ActionResponseSerializer implements MessageSerializer<ActionResponse> {
    public static final ActionResponseSerializer INSTANCE;

    static {
        INSTANCE = new ActionResponseSerializer();
    }

    private ActionResponseSerializer() {
    }

    @Override
    public boolean writeMessage(ActionResponse msg, MessageWriter writer) throws
            MessageMappingException {
        ActionResponseImpl message = (ActionResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("resultByteArray", message.resultByteArray());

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
