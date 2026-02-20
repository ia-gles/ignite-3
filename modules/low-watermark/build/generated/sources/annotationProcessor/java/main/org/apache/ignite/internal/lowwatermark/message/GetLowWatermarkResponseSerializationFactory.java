package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetLowWatermarkResponseSerializationFactory implements MessageSerializationFactory<GetLowWatermarkResponse> {
    private final LowWatermarkMessagesFactory messageFactory;

    public GetLowWatermarkResponseSerializationFactory(LowWatermarkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetLowWatermarkResponse> createDeserializer() {
        return new GetLowWatermarkResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetLowWatermarkResponse> createSerializer() {
        return GetLowWatermarkResponseSerializer.INSTANCE;
    }
}
