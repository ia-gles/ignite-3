package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class HandshakeFinishMessageDeserializer implements MessageDeserializer<HandshakeFinishMessage> {
    private final HandshakeFinishMessageBuilder msg;

    HandshakeFinishMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.handshakeFinishMessage();
    }

    @Override
    public Class<HandshakeFinishMessage> klass() {
        return HandshakeFinishMessage.class;
    }

    @Override
    public HandshakeFinishMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("receivedCount");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.receivedCount(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(HandshakeFinishMessage.class);
    }
}
