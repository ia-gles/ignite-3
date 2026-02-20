package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class PrepareInitCompleteMessageDeserializer implements MessageDeserializer<PrepareInitCompleteMessage> {
    private final PrepareInitCompleteMessageBuilder msg;

    PrepareInitCompleteMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.prepareInitCompleteMessage();
    }

    @Override
    public Class<PrepareInitCompleteMessage> klass() {
        return PrepareInitCompleteMessage.class;
    }

    @Override
    public PrepareInitCompleteMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(PrepareInitCompleteMessage.class);
    }
}
