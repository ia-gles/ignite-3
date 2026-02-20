package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class SuccessResponseMessageDeserializer implements MessageDeserializer<SuccessResponseMessage> {
    private final SuccessResponseMessageBuilder msg;

    SuccessResponseMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.successResponseMessage();
    }

    @Override
    public Class<SuccessResponseMessage> klass() {
        return SuccessResponseMessage.class;
    }

    @Override
    public SuccessResponseMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(SuccessResponseMessage.class);
    }
}
