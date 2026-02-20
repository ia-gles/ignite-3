package org.apache.ignite.internal.metrics.messaging;

import java.lang.Override;
import org.apache.ignite.internal.metrics.message.MetricDisableRequestImpl;
import org.apache.ignite.internal.metrics.message.MetricDisableRequestSerializationFactory;
import org.apache.ignite.internal.metrics.message.MetricDisableResponseImpl;
import org.apache.ignite.internal.metrics.message.MetricDisableResponseSerializationFactory;
import org.apache.ignite.internal.metrics.message.MetricEnableRequestImpl;
import org.apache.ignite.internal.metrics.message.MetricEnableRequestSerializationFactory;
import org.apache.ignite.internal.metrics.message.MetricEnableResponseImpl;
import org.apache.ignite.internal.metrics.message.MetricEnableResponseSerializationFactory;
import org.apache.ignite.internal.metrics.message.MetricSourcesRequestImpl;
import org.apache.ignite.internal.metrics.message.MetricSourcesRequestSerializationFactory;
import org.apache.ignite.internal.metrics.message.MetricSourcesResponseImpl;
import org.apache.ignite.internal.metrics.message.MetricSourcesResponseSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class MetricMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new MetricMessagesFactory();

        registry.registerFactory(MetricSourcesResponseImpl.GROUP_TYPE, MetricSourcesResponseImpl.TYPE, new MetricSourcesResponseSerializationFactory(messageFactory));
        registry.registerFactory(MetricEnableRequestImpl.GROUP_TYPE, MetricEnableRequestImpl.TYPE, new MetricEnableRequestSerializationFactory(messageFactory));
        registry.registerFactory(MetricDisableRequestImpl.GROUP_TYPE, MetricDisableRequestImpl.TYPE, new MetricDisableRequestSerializationFactory(messageFactory));
        registry.registerFactory(MetricSourcesRequestImpl.GROUP_TYPE, MetricSourcesRequestImpl.TYPE, new MetricSourcesRequestSerializationFactory(messageFactory));
        registry.registerFactory(MetricEnableResponseImpl.GROUP_TYPE, MetricEnableResponseImpl.TYPE, new MetricEnableResponseSerializationFactory(messageFactory));
        registry.registerFactory(MetricDisableResponseImpl.GROUP_TYPE, MetricDisableResponseImpl.TYPE, new MetricDisableResponseSerializationFactory(messageFactory));
    }
}
