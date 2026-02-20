package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricEnableRequestSerializationFactory implements MessageSerializationFactory<MetricEnableRequest> {
    private final MetricMessagesFactory messageFactory;

    public MetricEnableRequestSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricEnableRequest> createDeserializer() {
        return new MetricEnableRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricEnableRequest> createSerializer() {
        return MetricEnableRequestSerializer.INSTANCE;
    }
}
