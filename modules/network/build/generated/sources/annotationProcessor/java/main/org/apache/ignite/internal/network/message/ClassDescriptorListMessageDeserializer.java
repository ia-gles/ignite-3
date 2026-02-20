package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import java.util.Collection;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClassDescriptorListMessageDeserializer implements MessageDeserializer<ClassDescriptorListMessage> {
    private final ClassDescriptorListMessageBuilder msg;

    ClassDescriptorListMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.classDescriptorListMessage();
    }

    @Override
    public Class<ClassDescriptorListMessage> klass() {
        return ClassDescriptorListMessage.class;
    }

    @Override
    public ClassDescriptorListMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<ClassDescriptorMessage> tmp = reader.readCollection("messages", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.messages(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClassDescriptorListMessage.class);
    }
}
