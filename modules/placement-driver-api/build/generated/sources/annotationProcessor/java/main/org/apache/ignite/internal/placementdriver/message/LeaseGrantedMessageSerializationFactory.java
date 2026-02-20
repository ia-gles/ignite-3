package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class LeaseGrantedMessageSerializationFactory implements MessageSerializationFactory<LeaseGrantedMessage> {
    private final PlacementDriverMessagesFactory messageFactory;

    public LeaseGrantedMessageSerializationFactory(PlacementDriverMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LeaseGrantedMessage> createDeserializer() {
        return new LeaseGrantedMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LeaseGrantedMessage> createSerializer() {
        return LeaseGrantedMessageSerializer.INSTANCE;
    }
}
