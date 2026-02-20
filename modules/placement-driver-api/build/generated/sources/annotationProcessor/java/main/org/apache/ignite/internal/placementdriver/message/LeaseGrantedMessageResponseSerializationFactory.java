package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class LeaseGrantedMessageResponseSerializationFactory implements MessageSerializationFactory<LeaseGrantedMessageResponse> {
    private final PlacementDriverMessagesFactory messageFactory;

    public LeaseGrantedMessageResponseSerializationFactory(
            PlacementDriverMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LeaseGrantedMessageResponse> createDeserializer() {
        return new LeaseGrantedMessageResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LeaseGrantedMessageResponse> createSerializer() {
        return LeaseGrantedMessageResponseSerializer.INSTANCE;
    }
}
