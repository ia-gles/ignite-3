package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class RefuseJoinMessageDeserializer implements MessageDeserializer<RefuseJoinMessage> {
    private final RefuseJoinMessageBuilder msg;

    RefuseJoinMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.refuseJoinMessage();
    }

    @Override
    public Class<RefuseJoinMessage> klass() {
        return RefuseJoinMessage.class;
    }

    @Override
    public RefuseJoinMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("reason");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.reason(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RefuseJoinMessage.class);
    }
}
