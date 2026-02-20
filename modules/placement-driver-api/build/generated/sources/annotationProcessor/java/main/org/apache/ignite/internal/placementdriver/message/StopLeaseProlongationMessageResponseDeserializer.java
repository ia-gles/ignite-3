package org.apache.ignite.internal.placementdriver.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StopLeaseProlongationMessageResponseDeserializer implements MessageDeserializer<StopLeaseProlongationMessageResponse> {
    private final StopLeaseProlongationMessageResponseBuilder msg;

    StopLeaseProlongationMessageResponseDeserializer(
            PlacementDriverMessagesFactory messageFactory) {
        this.msg = messageFactory.stopLeaseProlongationMessageResponse();
    }

    @Override
    public Class<StopLeaseProlongationMessageResponse> klass() {
        return StopLeaseProlongationMessageResponse.class;
    }

    @Override
    public StopLeaseProlongationMessageResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("deniedLeaseExpirationTimeLong");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.deniedLeaseExpirationTimeLong(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(StopLeaseProlongationMessageResponse.class);
    }
}
