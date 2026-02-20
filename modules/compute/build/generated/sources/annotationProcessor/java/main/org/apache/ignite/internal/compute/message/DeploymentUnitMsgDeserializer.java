package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class DeploymentUnitMsgDeserializer implements MessageDeserializer<DeploymentUnitMsg> {
    private final DeploymentUnitMsgBuilder msg;

    DeploymentUnitMsgDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.deploymentUnitMsg();
    }

    @Override
    public Class<DeploymentUnitMsg> klass() {
        return DeploymentUnitMsg.class;
    }

    @Override
    public DeploymentUnitMsg getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("name");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.name(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("version");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.version(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(DeploymentUnitMsg.class);
    }
}
