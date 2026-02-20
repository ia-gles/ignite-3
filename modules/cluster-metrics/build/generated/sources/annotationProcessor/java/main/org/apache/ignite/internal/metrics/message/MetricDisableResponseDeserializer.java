package org.apache.ignite.internal.metrics.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.metrics.messaging.MetricMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetricDisableResponseDeserializer implements MessageDeserializer<MetricDisableResponse> {
    private final MetricDisableResponseBuilder msg;

    MetricDisableResponseDeserializer(MetricMessagesFactory messageFactory) {
        this.msg = messageFactory.metricDisableResponse();
    }

    @Override
    public Class<MetricDisableResponse> klass() {
        return MetricDisableResponse.class;
    }

    @Override
    public MetricDisableResponse getMessage() {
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

        return reader.afterMessageRead(MetricDisableResponse.class);
    }
}
