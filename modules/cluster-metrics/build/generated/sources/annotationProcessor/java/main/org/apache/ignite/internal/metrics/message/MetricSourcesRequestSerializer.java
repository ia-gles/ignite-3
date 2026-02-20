package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricSourcesRequestSerializer implements MessageSerializer<MetricSourcesRequest> {
    public static final MetricSourcesRequestSerializer INSTANCE;

    static {
        INSTANCE = new MetricSourcesRequestSerializer();
    }

    private MetricSourcesRequestSerializer() {
    }

    @Override
    public boolean writeMessage(MetricSourcesRequest msg, MessageWriter writer) throws
            MessageMappingException {
        MetricSourcesRequestImpl message = (MetricSourcesRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
