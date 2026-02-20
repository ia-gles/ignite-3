package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class DeploymentUnitSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new DeploymentUnitFactory();

        registry.registerFactory(StopDeployResponseImpl.GROUP_TYPE, StopDeployResponseImpl.TYPE, new StopDeployResponseSerializationFactory(messageFactory));
        registry.registerFactory(DownloadUnitRequestImpl.GROUP_TYPE, DownloadUnitRequestImpl.TYPE, new DownloadUnitRequestSerializationFactory(messageFactory));
        registry.registerFactory(DownloadUnitResponseImpl.GROUP_TYPE, DownloadUnitResponseImpl.TYPE, new DownloadUnitResponseSerializationFactory(messageFactory));
        registry.registerFactory(StopDeployRequestImpl.GROUP_TYPE, StopDeployRequestImpl.TYPE, new StopDeployRequestSerializationFactory(messageFactory));
    }
}
