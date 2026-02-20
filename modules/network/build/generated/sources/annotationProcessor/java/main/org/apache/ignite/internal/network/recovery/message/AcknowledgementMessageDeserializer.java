package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class AcknowledgementMessageDeserializer implements MessageDeserializer<AcknowledgementMessage> {
    private final AcknowledgementMessageBuilder msg;

    AcknowledgementMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.acknowledgementMessage();
    }

    @Override
    public Class<AcknowledgementMessage> klass() {
        return AcknowledgementMessage.class;
    }

    @Override
    public AcknowledgementMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("receivedMessages");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.receivedMessages(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(AcknowledgementMessage.class);
    }
}
