package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CmgPrepareInitMessageSerializer implements MessageSerializer<CmgPrepareInitMessage> {
    public static final CmgPrepareInitMessageSerializer INSTANCE;

    static {
        INSTANCE = new CmgPrepareInitMessageSerializer();
    }

    private CmgPrepareInitMessageSerializer() {
    }

    @Override
    public boolean writeMessage(CmgPrepareInitMessage msg, MessageWriter writer) throws
            MessageMappingException {
        CmgPrepareInitMessageImpl message = (CmgPrepareInitMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("initInitiatorColocationEnabled", message.initInitiatorColocationEnabled());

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
