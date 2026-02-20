package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricSourcesResponseSerializer implements MessageSerializer<MetricSourcesResponse> {
    public static final MetricSourcesResponseSerializer INSTANCE;

    static {
        INSTANCE = new MetricSourcesResponseSerializer();
    }

    private MetricSourcesResponseSerializer() {
    }

    @Override
    public boolean writeMessage(MetricSourcesResponse msg, MessageWriter writer) throws
            MessageMappingException {
        MetricSourcesResponseImpl message = (MetricSourcesResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("sourcesByteArray", message.sourcesByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByteArray("throwableByteArray", message.throwableByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
