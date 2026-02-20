package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class DeploymentUnitMsgSerializer implements MessageSerializer<DeploymentUnitMsg> {
    public static final DeploymentUnitMsgSerializer INSTANCE;

    static {
        INSTANCE = new DeploymentUnitMsgSerializer();
    }

    private DeploymentUnitMsgSerializer() {
    }

    @Override
    public boolean writeMessage(DeploymentUnitMsg msg, MessageWriter writer) throws
            MessageMappingException {
        DeploymentUnitMsgImpl message = (DeploymentUnitMsgImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("name", message.name());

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
