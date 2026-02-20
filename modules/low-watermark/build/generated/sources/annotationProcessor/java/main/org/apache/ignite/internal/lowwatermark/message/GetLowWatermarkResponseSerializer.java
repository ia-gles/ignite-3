package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetLowWatermarkResponseSerializer implements MessageSerializer<GetLowWatermarkResponse> {
    public static final GetLowWatermarkResponseSerializer INSTANCE;

    static {
        INSTANCE = new GetLowWatermarkResponseSerializer();
    }

    private GetLowWatermarkResponseSerializer() {
    }

    @Override
    public boolean writeMessage(GetLowWatermarkResponse msg, MessageWriter writer) throws
            MessageMappingException {
        GetLowWatermarkResponseImpl message = (GetLowWatermarkResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("lowWatermark", message.lowWatermark());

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
