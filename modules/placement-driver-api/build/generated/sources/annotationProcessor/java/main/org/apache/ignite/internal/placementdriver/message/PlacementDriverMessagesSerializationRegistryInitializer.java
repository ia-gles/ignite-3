package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class PlacementDriverMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new PlacementDriverMessagesFactory();

        registry.registerFactory(LeaseGrantedMessageImpl.GROUP_TYPE, LeaseGrantedMessageImpl.TYPE, new LeaseGrantedMessageSerializationFactory(messageFactory));
        registry.registerFactory(LeaseGrantedMessageResponseImpl.GROUP_TYPE, LeaseGrantedMessageResponseImpl.TYPE, new LeaseGrantedMessageResponseSerializationFactory(messageFactory));
        registry.registerFactory(StopLeaseProlongationMessageResponseImpl.GROUP_TYPE, StopLeaseProlongationMessageResponseImpl.TYPE, new StopLeaseProlongationMessageResponseSerializationFactory(messageFactory));
        registry.registerFactory(StopLeaseProlongationMessageImpl.GROUP_TYPE, StopLeaseProlongationMessageImpl.TYPE, new StopLeaseProlongationMessageSerializationFactory(messageFactory));
    }
}
