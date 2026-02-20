package org.apache.ignite.internal.deployunit.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StopDeployResponseDeserializer implements MessageDeserializer<StopDeployResponse> {
    private final StopDeployResponseBuilder msg;

    StopDeployResponseDeserializer(DeploymentUnitFactory messageFactory) {
        this.msg = messageFactory.stopDeployResponse();
    }

    @Override
    public Class<StopDeployResponse> klass() {
        return StopDeployResponse.class;
    }

    @Override
    public StopDeployResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(StopDeployResponse.class);
    }
}
