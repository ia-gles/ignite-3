package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessage;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InvokeResponseDeserializer implements MessageDeserializer<InvokeResponse> {
    private final InvokeResponseBuilder msg;

    InvokeResponseDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.invokeResponse();
    }

    @Override
    public Class<InvokeResponse> klass() {
        return InvokeResponse.class;
    }

    @Override
    public InvokeResponse getMessage() {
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

        return reader.afterMessageRead(InvokeResponse.class);
    }
}
