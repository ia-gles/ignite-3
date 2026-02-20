package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricDisableResponseSerializationFactory implements MessageSerializationFactory<MetricDisableResponse> {
    private final MetricMessagesFactory messageFactory;

    public MetricDisableResponseSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricDisableResponse> createDeserializer() {
        return new MetricDisableResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricDisableResponse> createSerializer() {
        return MetricDisableResponseSerializer.INSTANCE;
    }
}
