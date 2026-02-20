package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetLowWatermarkResponseDeserializer implements MessageDeserializer<GetLowWatermarkResponse> {
    private final GetLowWatermarkResponseBuilder msg;

    GetLowWatermarkResponseDeserializer(LowWatermarkMessagesFactory messageFactory) {
        this.msg = messageFactory.getLowWatermarkResponse();
    }

    @Override
    public Class<GetLowWatermarkResponse> klass() {
        return GetLowWatermarkResponse.class;
    }

    @Override
    public GetLowWatermarkResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("lowWatermark");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lowWatermark(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(GetLowWatermarkResponse.class);
    }
}
