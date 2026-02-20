package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class MetaStorageCommandsSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new MetaStorageCommandsFactory();

        registry.registerFactory(EvictIdempotentCommandsCacheCommandImpl.GROUP_TYPE, EvictIdempotentCommandsCacheCommandImpl.TYPE, new EvictIdempotentCommandsCacheCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetPrefixCommandImpl.GROUP_TYPE, GetPrefixCommandImpl.TYPE, new GetPrefixCommandSerializationFactory(messageFactory));
        registry.registerFactory(InvokeCommandImpl.GROUP_TYPE, InvokeCommandImpl.TYPE, new InvokeCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetRangeCommandImpl.GROUP_TYPE, GetRangeCommandImpl.TYPE, new GetRangeCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetCommandImpl.GROUP_TYPE, GetCommandImpl.TYPE, new GetCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetChecksumCommandImpl.GROUP_TYPE, GetChecksumCommandImpl.TYPE, new GetChecksumCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetAllCommandImpl.GROUP_TYPE, GetAllCommandImpl.TYPE, new GetAllCommandSerializationFactory(messageFactory));
        registry.registerFactory(RemoveByPrefixCommandImpl.GROUP_TYPE, RemoveByPrefixCommandImpl.TYPE, new RemoveByPrefixCommandSerializationFactory(messageFactory));
        registry.registerFactory(SyncTimeCommandImpl.GROUP_TYPE, SyncTimeCommandImpl.TYPE, new SyncTimeCommandSerializationFactory(messageFactory));
        registry.registerFactory(RemoveCommandImpl.GROUP_TYPE, RemoveCommandImpl.TYPE, new RemoveCommandSerializationFactory(messageFactory));
        registry.registerFactory(GetCurrentRevisionsCommandImpl.GROUP_TYPE, GetCurrentRevisionsCommandImpl.TYPE, new GetCurrentRevisionsCommandSerializationFactory(messageFactory));
        registry.registerFactory(PutCommandImpl.GROUP_TYPE, PutCommandImpl.TYPE, new PutCommandSerializationFactory(messageFactory));
        registry.registerFactory(CompactionCommandImpl.GROUP_TYPE, CompactionCommandImpl.TYPE, new CompactionCommandSerializationFactory(messageFactory));
        registry.registerFactory(PutAllCommandImpl.GROUP_TYPE, PutAllCommandImpl.TYPE, new PutAllCommandSerializationFactory(messageFactory));
        registry.registerFactory(MultiInvokeCommandImpl.GROUP_TYPE, MultiInvokeCommandImpl.TYPE, new MultiInvokeCommandSerializationFactory(messageFactory));
        registry.registerFactory(RemoveAllCommandImpl.GROUP_TYPE, RemoveAllCommandImpl.TYPE, new RemoveAllCommandSerializationFactory(messageFactory));
    }
}
