package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricSourcesResponseDeserializer implements MessageDeserializer<MetricSourcesResponse> {
    private final MetricSourcesResponseBuilder msg;

    MetricSourcesResponseDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricSourcesResponse();
    }

    @Override
    public Class<MetricSourcesResponse> klass() {
        return MetricSourcesResponse.class;
    }

    @Override
    public MetricSourcesResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("sourcesByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.sourcesByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                byte[] tmp = reader.readByteArray("throwableByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.throwableByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(MetricSourcesResponse.class);
    }
}
