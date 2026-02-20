package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricDisableRequestSerializer implements MessageSerializer<MetricDisableRequest> {
    public static final MetricDisableRequestSerializer INSTANCE;

    static {
        INSTANCE = new MetricDisableRequestSerializer();
    }

    private MetricDisableRequestSerializer() {
    }

    @Override
    public boolean writeMessage(MetricDisableRequest msg, MessageWriter writer) throws
            MessageMappingException {
        MetricDisableRequestImpl message = (MetricDisableRequestImpl) msg;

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
