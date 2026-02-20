package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class FieldDescriptorMessageDeserializer implements MessageDeserializer<FieldDescriptorMessage> {
    private final FieldDescriptorMessageBuilder msg;

    FieldDescriptorMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.fieldDescriptorMessage();
    }

    @Override
    public Class<FieldDescriptorMessage> klass() {
        return FieldDescriptorMessage.class;
    }

    @Override
    public FieldDescriptorMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("className");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.className(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                byte tmp = reader.readByte("flags");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.flags(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("name");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.name(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                int tmp = reader.readInt("typeDescriptorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.typeDescriptorId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(FieldDescriptorMessage.class);
    }
}
