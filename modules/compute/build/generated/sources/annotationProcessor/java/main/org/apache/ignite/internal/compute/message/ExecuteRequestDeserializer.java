package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ExecuteRequestDeserializer implements MessageDeserializer<ExecuteRequest> {
    private final ExecuteRequestBuilder msg;

    ExecuteRequestDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.executeRequest();
    }

    @Override
    public Class<ExecuteRequest> klass() {
        return ExecuteRequest.class;
    }

    @Override
    public ExecuteRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<DeploymentUnitMsg> tmp = reader.readList("deploymentUnits", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.deploymentUnits(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                byte[] tmp = reader.readByteArray("executeOptionsByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.executeOptionsByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                byte[] tmp = reader.readByteArray("inputByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.inputByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("jobClassName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.jobClassName(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ExecuteRequest.class);
    }
}
