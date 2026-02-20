package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessage;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InvokeRequestDeserializer implements MessageDeserializer<InvokeRequest> {
    private final InvokeRequestBuilder msg;

    InvokeRequestDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.invokeRequest();
    }

    @Override
    public Class<InvokeRequest> klass() {
        return InvokeRequest.class;
    }

    @Override
    public InvokeRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("correlationId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.correlationId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                NetworkMessage tmp = reader.readMessage("message");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.message(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(InvokeRequest.class);
    }
}
