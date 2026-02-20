package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class DownloadUnitResponseSerializationFactory implements MessageSerializationFactory<DownloadUnitResponse> {
    private final DeploymentUnitFactory messageFactory;

    public DownloadUnitResponseSerializationFactory(DeploymentUnitFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<DownloadUnitResponse> createDeserializer() {
        return new DownloadUnitResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<DownloadUnitResponse> createSerializer() {
        return DownloadUnitResponseSerializer.INSTANCE;
    }
}
