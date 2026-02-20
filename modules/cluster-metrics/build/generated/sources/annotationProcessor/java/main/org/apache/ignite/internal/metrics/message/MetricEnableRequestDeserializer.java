package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricEnableRequestDeserializer implements MessageDeserializer<MetricEnableRequest> {
    private final MetricEnableRequestBuilder msg;

    MetricEnableRequestDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricEnableRequest();
    }

    @Override
    public Class<MetricEnableRequest> klass() {
        return MetricEnableRequest.class;
    }

    @Override
    public MetricEnableRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("sourceName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.sourceName(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(MetricEnableRequest.class);
    }
}
