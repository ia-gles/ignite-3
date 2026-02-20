package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricEnableResponseDeserializer implements MessageDeserializer<MetricEnableResponse> {
    private final MetricEnableResponseBuilder msg;

    MetricEnableResponseDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricEnableResponse();
    }

    @Override
    public Class<MetricEnableResponse> klass() {
        return MetricEnableResponse.class;
    }

    @Override
    public MetricEnableResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("throwableByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.throwableByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(MetricEnableResponse.class);
    }
}
