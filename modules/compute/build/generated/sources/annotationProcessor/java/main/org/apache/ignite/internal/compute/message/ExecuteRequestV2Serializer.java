package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ExecuteRequestV2Serializer implements MessageSerializer<ExecuteRequestV2> {
    public static final ExecuteRequestV2Serializer INSTANCE;

    static {
        INSTANCE = new ExecuteRequestV2Serializer();
    }

    private ExecuteRequestV2Serializer() {
    }

    @Override
    public boolean writeMessage(ExecuteRequestV2 msg, MessageWriter writer) throws
            MessageMappingException {
        ExecuteRequestV2Impl message = (ExecuteRequestV2Impl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 5)) {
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
            case 4: {
                boolean written = writer.writeByteArray("metadataBuilderByteArray", message.metadataBuilderByteArray());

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
