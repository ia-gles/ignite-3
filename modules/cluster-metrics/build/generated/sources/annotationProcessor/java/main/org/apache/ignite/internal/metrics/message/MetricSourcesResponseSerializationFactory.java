package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricSourcesResponseSerializationFactory implements MessageSerializationFactory<MetricSourcesResponse> {
    private final MetricMessagesFactory messageFactory;

    public MetricSourcesResponseSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricSourcesResponse> createDeserializer() {
        return new MetricSourcesResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricSourcesResponse> createSerializer() {
        return MetricSourcesResponseSerializer.INSTANCE;
    }
}
