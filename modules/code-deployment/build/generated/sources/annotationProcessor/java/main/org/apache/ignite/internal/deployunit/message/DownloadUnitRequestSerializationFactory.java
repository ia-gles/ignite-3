package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class DownloadUnitRequestSerializationFactory implements MessageSerializationFactory<DownloadUnitRequest> {
    private final DeploymentUnitFactory messageFactory;

    public DownloadUnitRequestSerializationFactory(DeploymentUnitFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<DownloadUnitRequest> createDeserializer() {
        return new DownloadUnitRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<DownloadUnitRequest> createSerializer() {
        return DownloadUnitRequestSerializer.INSTANCE;
    }
}
