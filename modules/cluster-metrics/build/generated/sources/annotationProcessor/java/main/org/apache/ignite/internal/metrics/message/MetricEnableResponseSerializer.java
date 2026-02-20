package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricEnableResponseSerializer implements MessageSerializer<MetricEnableResponse> {
    public static final MetricEnableResponseSerializer INSTANCE;

    static {
        INSTANCE = new MetricEnableResponseSerializer();
    }

    private MetricEnableResponseSerializer() {
    }

    @Override
    public boolean writeMessage(MetricEnableResponse msg, MessageWriter writer) throws
            MessageMappingException {
        MetricEnableResponseImpl message = (MetricEnableResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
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
