package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetLowWatermarkRequestSerializer implements MessageSerializer<GetLowWatermarkRequest> {
    public static final GetLowWatermarkRequestSerializer INSTANCE;

    static {
        INSTANCE = new GetLowWatermarkRequestSerializer();
    }

    private GetLowWatermarkRequestSerializer() {
    }

    @Override
    public boolean writeMessage(GetLowWatermarkRequest msg, MessageWriter writer) throws
            MessageMappingException {
        GetLowWatermarkRequestImpl message = (GetLowWatermarkRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
