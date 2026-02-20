package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ProbeMessageSerializer implements MessageSerializer<ProbeMessage> {
    public static final ProbeMessageSerializer INSTANCE;

    static {
        INSTANCE = new ProbeMessageSerializer();
    }

    private ProbeMessageSerializer() {
    }

    @Override
    public boolean writeMessage(ProbeMessage msg, MessageWriter writer) throws
            MessageMappingException {
        ProbeMessageImpl message = (ProbeMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByte("dummy", message.dummy());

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
