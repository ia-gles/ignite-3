package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetLowWatermarkRequestDeserializer implements MessageDeserializer<GetLowWatermarkRequest> {
    private final GetLowWatermarkRequestBuilder msg;

    GetLowWatermarkRequestDeserializer(LowWatermarkMessagesFactory messageFactory) {
        this.msg = messageFactory.getLowWatermarkRequest();
    }

    @Override
    public Class<GetLowWatermarkRequest> klass() {
        return GetLowWatermarkRequest.class;
    }

    @Override
    public GetLowWatermarkRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(GetLowWatermarkRequest.class);
    }
}
