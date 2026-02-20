package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StopDeployResponseSerializationFactory implements MessageSerializationFactory<StopDeployResponse> {
    private final DeploymentUnitFactory messageFactory;

    public StopDeployResponseSerializationFactory(DeploymentUnitFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StopDeployResponse> createDeserializer() {
        return new StopDeployResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StopDeployResponse> createSerializer() {
        return StopDeployResponseSerializer.INSTANCE;
    }
}
