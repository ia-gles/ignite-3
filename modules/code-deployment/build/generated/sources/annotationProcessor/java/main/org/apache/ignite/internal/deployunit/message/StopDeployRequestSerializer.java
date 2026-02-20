package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StopDeployRequestSerializer implements MessageSerializer<StopDeployRequest> {
    public static final StopDeployRequestSerializer INSTANCE;

    static {
        INSTANCE = new StopDeployRequestSerializer();
    }

    private StopDeployRequestSerializer() {
    }

    @Override
    public boolean writeMessage(StopDeployRequest msg, MessageWriter writer) throws
            MessageMappingException {
        StopDeployRequestImpl message = (StopDeployRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("id", message.id());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("version", message.version());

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
