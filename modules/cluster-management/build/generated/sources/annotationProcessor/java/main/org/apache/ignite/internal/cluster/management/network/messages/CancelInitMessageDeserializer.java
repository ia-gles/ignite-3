package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CancelInitMessageDeserializer implements MessageDeserializer<CancelInitMessage> {
    private final CancelInitMessageBuilder msg;

    CancelInitMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.cancelInitMessage();
    }

    @Override
    public Class<CancelInitMessage> klass() {
        return CancelInitMessage.class;
    }

    @Override
    public CancelInitMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("reason");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.reason(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CancelInitMessage.class);
    }
}
