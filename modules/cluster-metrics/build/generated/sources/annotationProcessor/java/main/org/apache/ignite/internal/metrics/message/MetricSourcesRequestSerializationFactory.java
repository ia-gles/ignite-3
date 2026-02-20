package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricSourcesRequestSerializationFactory implements MessageSerializationFactory<MetricSourcesRequest> {
    private final MetricMessagesFactory messageFactory;

    public MetricSourcesRequestSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricSourcesRequest> createDeserializer() {
        return new MetricSourcesRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricSourcesRequest> createSerializer() {
        return MetricSourcesRequestSerializer.INSTANCE;
    }
}
