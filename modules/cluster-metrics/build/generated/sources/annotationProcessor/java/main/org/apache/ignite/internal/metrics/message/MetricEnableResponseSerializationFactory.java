package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricEnableResponseSerializationFactory implements MessageSerializationFactory<MetricEnableResponse> {
    private final MetricMessagesFactory messageFactory;

    public MetricEnableResponseSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricEnableResponse> createDeserializer() {
        return new MetricEnableResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricEnableResponse> createSerializer() {
        return MetricEnableResponseSerializer.INSTANCE;
    }
}
