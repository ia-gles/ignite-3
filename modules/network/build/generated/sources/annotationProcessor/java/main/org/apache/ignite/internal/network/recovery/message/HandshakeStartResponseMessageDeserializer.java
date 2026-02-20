package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.message.ClusterNodeMessage;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class HandshakeStartResponseMessageDeserializer implements MessageDeserializer<HandshakeStartResponseMessage> {
    private final HandshakeStartResponseMessageBuilder msg;

    HandshakeStartResponseMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.handshakeStartResponseMessage();
    }

    @Override
    public Class<HandshakeStartResponseMessage> klass() {
        return HandshakeStartResponseMessage.class;
    }

    @Override
    public HandshakeStartResponseMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterNodeMessage tmp = reader.readMessage("clientNode");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clientNode(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                short tmp = reader.readShort("connectionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.connectionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("receivedCount");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.receivedCount(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(HandshakeStartResponseMessage.class);
    }
}
