package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.message.ClusterNodeMessage;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class HandshakeStartMessageDeserializer implements MessageDeserializer<HandshakeStartMessage> {
    private final HandshakeStartMessageBuilder msg;

    HandshakeStartMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.handshakeStartMessage();
    }

    @Override
    public Class<HandshakeStartMessage> klass() {
        return HandshakeStartMessage.class;
    }

    @Override
    public HandshakeStartMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("productName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.productName(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("productVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.productVersion(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                UUID tmp = reader.readUuid("serverClusterId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverClusterId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                ClusterNodeMessage tmp = reader.readMessage("serverNode");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverNode(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(HandshakeStartMessage.class);
    }
}
