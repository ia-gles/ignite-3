package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StopDeployRequestSerializationFactory implements MessageSerializationFactory<StopDeployRequest> {
    private final DeploymentUnitFactory messageFactory;

    public StopDeployRequestSerializationFactory(DeploymentUnitFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StopDeployRequest> createDeserializer() {
        return new StopDeployRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StopDeployRequest> createSerializer() {
        return StopDeployRequestSerializer.INSTANCE;
    }
}
