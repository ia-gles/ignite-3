package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StopDeployResponseSerializer implements MessageSerializer<StopDeployResponse> {
    public static final StopDeployResponseSerializer INSTANCE;

    static {
        INSTANCE = new StopDeployResponseSerializer();
    }

    private StopDeployResponseSerializer() {
    }

    @Override
    public boolean writeMessage(StopDeployResponse msg, MessageWriter writer) throws
            MessageMappingException {
        StopDeployResponseImpl message = (StopDeployResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
