package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class DeploymentUnitMsgSerializationFactory implements MessageSerializationFactory<DeploymentUnitMsg> {
    private final ComputeMessagesFactory messageFactory;

    public DeploymentUnitMsgSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<DeploymentUnitMsg> createDeserializer() {
        return new DeploymentUnitMsgDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<DeploymentUnitMsg> createSerializer() {
        return DeploymentUnitMsgSerializer.INSTANCE;
    }
}
