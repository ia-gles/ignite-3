package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InitErrorMessageDeserializer implements MessageDeserializer<InitErrorMessage> {
    private final InitErrorMessageBuilder msg;

    InitErrorMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.initErrorMessage();
    }

    @Override
    public Class<InitErrorMessage> klass() {
        return InitErrorMessage.class;
    }

    @Override
    public InitErrorMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("cause");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cause(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                boolean tmp = reader.readBoolean("shouldCancel");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.shouldCancel(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(InitErrorMessage.class);
    }
}
