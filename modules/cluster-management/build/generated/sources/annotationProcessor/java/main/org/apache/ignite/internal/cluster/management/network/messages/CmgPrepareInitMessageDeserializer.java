package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CmgPrepareInitMessageDeserializer implements MessageDeserializer<CmgPrepareInitMessage> {
    private final CmgPrepareInitMessageBuilder msg;

    CmgPrepareInitMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.cmgPrepareInitMessage();
    }

    @Override
    public Class<CmgPrepareInitMessage> klass() {
        return CmgPrepareInitMessage.class;
    }

    @Override
    public CmgPrepareInitMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("initInitiatorColocationEnabled");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initInitiatorColocationEnabled(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CmgPrepareInitMessage.class);
    }
}
