package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class HandshakeRejectedMessageDeserializer implements MessageDeserializer<HandshakeRejectedMessage> {
    private final HandshakeRejectedMessageBuilder msg;

    HandshakeRejectedMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.handshakeRejectedMessage();
    }

    @Override
    public Class<HandshakeRejectedMessage> klass() {
        return HandshakeRejectedMessage.class;
    }

    @Override
    public HandshakeRejectedMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("message");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.message(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("reasonString");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.reasonString(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(HandshakeRejectedMessage.class);
    }
}
