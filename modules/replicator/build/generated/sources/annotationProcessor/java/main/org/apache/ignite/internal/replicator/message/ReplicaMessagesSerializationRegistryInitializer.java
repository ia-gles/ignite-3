package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;
import org.apache.ignite.internal.replicator.command.SafeTimeSyncCommandImpl;
import org.apache.ignite.internal.replicator.command.SafeTimeSyncCommandSerializationFactory;

public class ReplicaMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new ReplicaMessagesFactory();

        registry.registerFactory(AwaitReplicaResponseImpl.GROUP_TYPE, AwaitReplicaResponseImpl.TYPE, new AwaitReplicaResponseSerializationFactory(messageFactory));
        registry.registerFactory(AwaitReplicaRequestImpl.GROUP_TYPE, AwaitReplicaRequestImpl.TYPE, new AwaitReplicaRequestSerializationFactory(messageFactory));
        registry.registerFactory(SafeTimeSyncCommandImpl.GROUP_TYPE, SafeTimeSyncCommandImpl.TYPE, new SafeTimeSyncCommandSerializationFactory(messageFactory));
        registry.registerFactory(ReplicaResponseImpl.GROUP_TYPE, ReplicaResponseImpl.TYPE, new ReplicaResponseSerializationFactory(messageFactory));
        registry.registerFactory(PrimaryReplicaChangeCommandImpl.GROUP_TYPE, PrimaryReplicaChangeCommandImpl.TYPE, new PrimaryReplicaChangeCommandSerializationFactory(messageFactory));
        registry.registerFactory(ReplicaSafeTimeSyncRequestImpl.GROUP_TYPE, ReplicaSafeTimeSyncRequestImpl.TYPE, new ReplicaSafeTimeSyncRequestSerializationFactory(messageFactory));
        registry.registerFactory(TablePartitionIdMessageImpl.GROUP_TYPE, TablePartitionIdMessageImpl.TYPE, new TablePartitionIdMessageSerializationFactory(messageFactory));
        registry.registerFactory(ErrorTimestampAwareReplicaResponseImpl.GROUP_TYPE, ErrorTimestampAwareReplicaResponseImpl.TYPE, new ErrorTimestampAwareReplicaResponseSerializationFactory(messageFactory));
        registry.registerFactory(ZonePartitionIdMessageImpl.GROUP_TYPE, ZonePartitionIdMessageImpl.TYPE, new ZonePartitionIdMessageSerializationFactory(messageFactory));
        registry.registerFactory(ErrorReplicaResponseImpl.GROUP_TYPE, ErrorReplicaResponseImpl.TYPE, new ErrorReplicaResponseSerializationFactory(messageFactory));
        registry.registerFactory(TimestampAwareReplicaResponseImpl.GROUP_TYPE, TimestampAwareReplicaResponseImpl.TYPE, new TimestampAwareReplicaResponseSerializationFactory(messageFactory));
    }
}
