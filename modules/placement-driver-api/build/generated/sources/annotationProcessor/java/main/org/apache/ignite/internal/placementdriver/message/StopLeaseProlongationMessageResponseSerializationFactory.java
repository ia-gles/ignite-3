package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StopLeaseProlongationMessageResponseSerializationFactory implements MessageSerializationFactory<StopLeaseProlongationMessageResponse> {
    private final PlacementDriverMessagesFactory messageFactory;

    public StopLeaseProlongationMessageResponseSerializationFactory(
            PlacementDriverMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StopLeaseProlongationMessageResponse> createDeserializer() {
        return new StopLeaseProlongationMessageResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StopLeaseProlongationMessageResponse> createSerializer() {
        return StopLeaseProlongationMessageResponseSerializer.INSTANCE;
    }
}
