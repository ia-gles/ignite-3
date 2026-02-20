package org.apache.ignite.internal.placementdriver.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class LeaseGrantedMessageResponseDeserializer implements MessageDeserializer<LeaseGrantedMessageResponse> {
    private final LeaseGrantedMessageResponseBuilder msg;

    LeaseGrantedMessageResponseDeserializer(PlacementDriverMessagesFactory messageFactory) {
        this.msg = messageFactory.leaseGrantedMessageResponse();
    }

    @Override
    public Class<LeaseGrantedMessageResponse> klass() {
        return LeaseGrantedMessageResponse.class;
    }

    @Override
    public LeaseGrantedMessageResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("accepted");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.accepted(tmp);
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

        return reader.afterMessageRead(LeaseGrantedMessageResponse.class);
    }
}
