package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricDisableRequestDeserializer implements MessageDeserializer<MetricDisableRequest> {
    private final MetricDisableRequestBuilder msg;

    MetricDisableRequestDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricDisableRequest();
    }

    @Override
    public Class<MetricDisableRequest> klass() {
        return MetricDisableRequest.class;
    }

    @Override
    public MetricDisableRequest getMessage() {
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

        return reader.afterMessageRead(MetricDisableRequest.class);
    }
}
