package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricSourcesRequestDeserializer implements MessageDeserializer<MetricSourcesRequest> {
    private final MetricSourcesRequestBuilder msg;

    MetricSourcesRequestDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricSourcesRequest();
    }

    @Override
    public Class<MetricSourcesRequest> klass() {
        return MetricSourcesRequest.class;
    }

    @Override
    public MetricSourcesRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(MetricSourcesRequest.class);
    }
}
