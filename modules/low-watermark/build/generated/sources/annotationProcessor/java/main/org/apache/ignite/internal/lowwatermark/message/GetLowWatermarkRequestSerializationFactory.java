package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetLowWatermarkRequestSerializationFactory implements MessageSerializationFactory<GetLowWatermarkRequest> {
    private final LowWatermarkMessagesFactory messageFactory;

    public GetLowWatermarkRequestSerializationFactory(LowWatermarkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetLowWatermarkRequest> createDeserializer() {
        return new GetLowWatermarkRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetLowWatermarkRequest> createSerializer() {
        return GetLowWatermarkRequestSerializer.INSTANCE;
    }
}
