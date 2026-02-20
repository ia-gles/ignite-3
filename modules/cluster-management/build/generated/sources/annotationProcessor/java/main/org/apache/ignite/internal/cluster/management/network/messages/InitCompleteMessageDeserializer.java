package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InitCompleteMessageDeserializer implements MessageDeserializer<InitCompleteMessage> {
    private final InitCompleteMessageBuilder msg;

    InitCompleteMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.initCompleteMessage();
    }

    @Override
    public Class<InitCompleteMessage> klass() {
        return InitCompleteMessage.class;
    }

    @Override
    public InitCompleteMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(InitCompleteMessage.class);
    }
}
