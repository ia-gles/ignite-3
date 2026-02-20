package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.apache.ignite.internal.network.NetworkMessage;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ScaleCubeMessageDeserializer implements MessageDeserializer<ScaleCubeMessage> {
    private final ScaleCubeMessageBuilder msg;

    ScaleCubeMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.scaleCubeMessage();
    }

    @Override
    public Class<ScaleCubeMessage> klass() {
        return ScaleCubeMessage.class;
    }

    @Override
    public ScaleCubeMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("dataByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.dataByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Map<String, String> tmp = reader.readMap("headers", MessageCollectionItemType.STRING, MessageCollectionItemType.STRING, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.headers(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                NetworkMessage tmp = reader.readMessage("message");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.message(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ScaleCubeMessage.class);
    }
}
