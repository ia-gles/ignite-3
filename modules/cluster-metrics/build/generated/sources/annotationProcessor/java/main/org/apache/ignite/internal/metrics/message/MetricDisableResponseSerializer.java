package org.apache.ignite.internal.metrics.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetricDisableResponseSerializer implements MessageSerializer<MetricDisableResponse> {
    public static final MetricDisableResponseSerializer INSTANCE;

    static {
        INSTANCE = new MetricDisableResponseSerializer();
    }

    private MetricDisableResponseSerializer() {
    }

    @Override
    public boolean writeMessage(MetricDisableResponse msg, MessageWriter writer) throws
            MessageMappingException {
        MetricDisableResponseImpl message = (MetricDisableResponseImpl) msg;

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
