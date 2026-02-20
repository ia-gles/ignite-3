package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StopLeaseProlongationMessageSerializationFactory implements MessageSerializationFactory<StopLeaseProlongationMessage> {
    private final PlacementDriverMessagesFactory messageFactory;

    public StopLeaseProlongationMessageSerializationFactory(
            PlacementDriverMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StopLeaseProlongationMessage> createDeserializer() {
        return new StopLeaseProlongationMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StopLeaseProlongationMessage> createSerializer() {
        return StopLeaseProlongationMessageSerializer.INSTANCE;
    }
}
