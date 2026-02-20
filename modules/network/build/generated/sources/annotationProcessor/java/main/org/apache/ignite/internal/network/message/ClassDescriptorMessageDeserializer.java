package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClassDescriptorMessageDeserializer implements MessageDeserializer<ClassDescriptorMessage> {
    private final ClassDescriptorMessageBuilder msg;

    ClassDescriptorMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.classDescriptorMessage();
    }

    @Override
    public Class<ClassDescriptorMessage> klass() {
        return ClassDescriptorMessage.class;
    }

    @Override
    public ClassDescriptorMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte tmp = reader.readByte("attributes");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.attributes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("className");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.className(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                int tmp = reader.readInt("componentTypeDescriptorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.componentTypeDescriptorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("componentTypeName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.componentTypeName(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                int tmp = reader.readInt("descriptorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.descriptorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                Collection<FieldDescriptorMessage> tmp = reader.readCollection("fields", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.fields(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                byte tmp = reader.readByte("serializationFlags");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serializationFlags(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                byte tmp = reader.readByte("serializationType");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serializationType(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                int tmp = reader.readInt("superClassDescriptorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.superClassDescriptorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                String tmp = reader.readString("superClassName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.superClassName(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClassDescriptorMessage.class);
    }
}
