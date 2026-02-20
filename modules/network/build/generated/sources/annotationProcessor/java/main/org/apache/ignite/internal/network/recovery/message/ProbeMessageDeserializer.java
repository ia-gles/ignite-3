package org.apache.ignite.internal.network.recovery.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ProbeMessageDeserializer implements MessageDeserializer<ProbeMessage> {
    private final ProbeMessageBuilder msg;

    ProbeMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.probeMessage();
    }

    @Override
    public Class<ProbeMessage> klass() {
        return ProbeMessage.class;
    }

    @Override
    public ProbeMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte tmp = reader.readByte("dummy");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.dummy(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ProbeMessage.class);
    }
}
