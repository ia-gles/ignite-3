package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetricDisableRequestSerializationFactory implements MessageSerializationFactory<MetricDisableRequest> {
    private final MetricMessagesFactory messageFactory;

    public MetricDisableRequestSerializationFactory(MetricMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetricDisableRequest> createDeserializer() {
        return new MetricDisableRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetricDisableRequest> createSerializer() {
        return MetricDisableRequestSerializer.INSTANCE;
    }
}
