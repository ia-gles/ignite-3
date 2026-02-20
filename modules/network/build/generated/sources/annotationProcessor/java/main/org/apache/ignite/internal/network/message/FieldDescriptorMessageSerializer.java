package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class FieldDescriptorMessageSerializer implements MessageSerializer<FieldDescriptorMessage> {
    public static final FieldDescriptorMessageSerializer INSTANCE;

    static {
        INSTANCE = new FieldDescriptorMessageSerializer();
    }

    private FieldDescriptorMessageSerializer() {
    }

    @Override
    public boolean writeMessage(FieldDescriptorMessage msg, MessageWriter writer) throws
            MessageMappingException {
        FieldDescriptorMessageImpl message = (FieldDescriptorMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("className", message.className());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByte("flags", message.flags());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("name", message.name());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeInt("typeDescriptorId", message.typeDescriptorId());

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
