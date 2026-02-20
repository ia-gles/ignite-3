package org.apache.ignite.internal.placementdriver.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class LeaseGrantedMessageDeserializer implements MessageDeserializer<LeaseGrantedMessage> {
    private final LeaseGrantedMessageBuilder msg;

    LeaseGrantedMessageDeserializer(PlacementDriverMessagesFactory messageFactory) {
        this.msg = messageFactory.leaseGrantedMessage();
    }

    @Override
    public Class<LeaseGrantedMessage> klass() {
        return LeaseGrantedMessage.class;
    }

    @Override
    public LeaseGrantedMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("force");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.force(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                byte[] tmp = reader.readByteArray("groupIdByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupIdByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("leaseExpirationTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaseExpirationTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("leaseStartTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaseStartTime(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LeaseGrantedMessage.class);
    }
}
