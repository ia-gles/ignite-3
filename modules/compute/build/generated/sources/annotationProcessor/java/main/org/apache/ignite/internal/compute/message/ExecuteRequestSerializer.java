package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ExecuteRequestSerializer implements MessageSerializer<ExecuteRequest> {
    public static final ExecuteRequestSerializer INSTANCE;

    static {
        INSTANCE = new ExecuteRequestSerializer();
    }

    private ExecuteRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ExecuteRequest msg, MessageWriter writer) throws
            MessageMappingException {
        ExecuteRequestImpl message = (ExecuteRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("deploymentUnits", message.deploymentUnits(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByteArray("executeOptionsByteArray", message.executeOptionsByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeByteArray("inputByteArray", message.inputByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeString("jobClassName", message.jobClassName());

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
