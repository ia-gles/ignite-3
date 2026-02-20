package org.apache.ignite.internal.placementdriver.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StopLeaseProlongationMessageDeserializer implements MessageDeserializer<StopLeaseProlongationMessage> {
    private final StopLeaseProlongationMessageBuilder msg;

    StopLeaseProlongationMessageDeserializer(PlacementDriverMessagesFactory messageFactory) {
        this.msg = messageFactory.stopLeaseProlongationMessage();
    }

    @Override
    public Class<StopLeaseProlongationMessage> klass() {
        return StopLeaseProlongationMessage.class;
    }

    @Override
    public StopLeaseProlongationMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("groupIdByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupIdByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("redirectProposal");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.redirectProposal(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(StopLeaseProlongationMessage.class);
    }
}
