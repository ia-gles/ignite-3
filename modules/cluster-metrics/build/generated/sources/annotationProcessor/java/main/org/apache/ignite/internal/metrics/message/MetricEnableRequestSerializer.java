package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricEnableRequestSerializer implements MessageSerializer<MetricEnableRequest> {
    public static final MetricEnableRequestSerializer INSTANCE;

    static {
        INSTANCE = new MetricEnableRequestSerializer();
    }

    private MetricEnableRequestSerializer() {
    }

    @Override
    public boolean writeMessage(MetricEnableRequest msg, MessageWriter writer) throws
            MessageMappingException {
        MetricEnableRequestImpl message = (MetricEnableRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("sourceName", message.sourceName());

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
