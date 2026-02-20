package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class LowWatermarkMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new LowWatermarkMessagesFactory();

        registry.registerFactory(GetLowWatermarkResponseImpl.GROUP_TYPE, GetLowWatermarkResponseImpl.TYPE, new GetLowWatermarkResponseSerializationFactory(messageFactory));
        registry.registerFactory(GetLowWatermarkRequestImpl.GROUP_TYPE, GetLowWatermarkRequestImpl.TYPE, new GetLowWatermarkRequestSerializationFactory(messageFactory));
    }
}
