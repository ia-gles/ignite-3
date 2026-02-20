package org.apache.ignite.internal.deployunit.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StopDeployRequestDeserializer implements MessageDeserializer<StopDeployRequest> {
    private final StopDeployRequestBuilder msg;

    StopDeployRequestDeserializer(DeploymentUnitFactory messageFactory) {
        this.msg = messageFactory.stopDeployRequest();
    }

    @Override
    public Class<StopDeployRequest> klass() {
        return StopDeployRequest.class;
    }

    @Override
    public StopDeployRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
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

        return reader.afterMessageRead(StopDeployRequest.class);
    }
}
