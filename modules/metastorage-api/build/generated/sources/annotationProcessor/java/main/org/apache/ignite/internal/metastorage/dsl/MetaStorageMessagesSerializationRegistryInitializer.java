package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.metastorage.CommandIdImpl;
import org.apache.ignite.internal.metastorage.CommandIdSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class MetaStorageMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new MetaStorageMessagesFactory();

        registry.registerFactory(IfStatementImpl.GROUP_TYPE, IfStatementImpl.TYPE, new IfStatementSerializationFactory(messageFactory));
        registry.registerFactory(CompoundConditionImpl.GROUP_TYPE, CompoundConditionImpl.TYPE, new CompoundConditionSerializationFactory(messageFactory));
        registry.registerFactory(CommandIdImpl.GROUP_TYPE, CommandIdImpl.TYPE, new CommandIdSerializationFactory(messageFactory));
        registry.registerFactory(ValueConditionImpl.GROUP_TYPE, ValueConditionImpl.TYPE, new ValueConditionSerializationFactory(messageFactory));
        registry.registerFactory(OperationImpl.GROUP_TYPE, OperationImpl.TYPE, new OperationSerializationFactory(messageFactory));
        registry.registerFactory(IifImpl.GROUP_TYPE, IifImpl.TYPE, new IifSerializationFactory(messageFactory));
        registry.registerFactory(SimpleConditionImpl.GROUP_TYPE, SimpleConditionImpl.TYPE, new SimpleConditionSerializationFactory(messageFactory));
        registry.registerFactory(RevisionConditionImpl.GROUP_TYPE, RevisionConditionImpl.TYPE, new RevisionConditionSerializationFactory(messageFactory));
        registry.registerFactory(UpdateStatementImpl.GROUP_TYPE, UpdateStatementImpl.TYPE, new UpdateStatementSerializationFactory(messageFactory));
        registry.registerFactory(StatementResultImpl.GROUP_TYPE, StatementResultImpl.TYPE, new StatementResultSerializationFactory(messageFactory));
        registry.registerFactory(UpdateImpl.GROUP_TYPE, UpdateImpl.TYPE, new UpdateSerializationFactory(messageFactory));
    }
}
