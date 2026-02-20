package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class SystemDisasterRecoveryMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new SystemDisasterRecoveryMessagesFactory();

        registry.registerFactory(BecomeMetastorageLeaderMessageImpl.GROUP_TYPE, BecomeMetastorageLeaderMessageImpl.TYPE, new BecomeMetastorageLeaderMessageSerializationFactory(messageFactory));
        registry.registerFactory(StartMetastorageRepairResponseImpl.GROUP_TYPE, StartMetastorageRepairResponseImpl.TYPE, new StartMetastorageRepairResponseSerializationFactory(messageFactory));
        registry.registerFactory(ResetClusterMessageImpl.GROUP_TYPE, ResetClusterMessageImpl.TYPE, new ResetClusterMessageSerializationFactory(messageFactory));
        registry.registerFactory(StartMetastorageRepairRequestImpl.GROUP_TYPE, StartMetastorageRepairRequestImpl.TYPE, new StartMetastorageRepairRequestSerializationFactory(messageFactory));
    }
}
