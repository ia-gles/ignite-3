package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.ClusterStateImpl;
import org.apache.ignite.internal.cluster.management.ClusterStateSerializationFactory;
import org.apache.ignite.internal.cluster.management.ClusterTagImpl;
import org.apache.ignite.internal.cluster.management.ClusterTagSerializationFactory;
import org.apache.ignite.internal.cluster.management.MetaStorageInfoImpl;
import org.apache.ignite.internal.cluster.management.MetaStorageInfoSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ChangeMetaStorageInfoCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ChangeMetaStorageInfoCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ClusterNodeMessageImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ClusterNodeMessageSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.InitCmgStateCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.InitCmgStateCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.JoinReadyCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.JoinReadyCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.JoinRequestCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.JoinRequestCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.NodesLeaveCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.NodesLeaveCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadLogicalTopologyCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadLogicalTopologyCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadMetaStorageInfoCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadMetaStorageInfoCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadStateCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadStateCommandSerializationFactory;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadValidatedNodesCommandImpl;
import org.apache.ignite.internal.cluster.management.raft.commands.ReadValidatedNodesCommandSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class CmgMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new CmgMessagesFactory();

        registry.registerFactory(PrepareInitCompleteMessageImpl.GROUP_TYPE, PrepareInitCompleteMessageImpl.TYPE, new PrepareInitCompleteMessageSerializationFactory(messageFactory));
        registry.registerFactory(CmgPrepareInitMessageImpl.GROUP_TYPE, CmgPrepareInitMessageImpl.TYPE, new CmgPrepareInitMessageSerializationFactory(messageFactory));
        registry.registerFactory(InitCmgStateCommandImpl.GROUP_TYPE, InitCmgStateCommandImpl.TYPE, new InitCmgStateCommandSerializationFactory(messageFactory));
        registry.registerFactory(JoinReadyCommandImpl.GROUP_TYPE, JoinReadyCommandImpl.TYPE, new JoinReadyCommandSerializationFactory(messageFactory));
        registry.registerFactory(ClusterNodeMessageImpl.GROUP_TYPE, ClusterNodeMessageImpl.TYPE, new ClusterNodeMessageSerializationFactory(messageFactory));
        registry.registerFactory(MetaStorageInfoImpl.GROUP_TYPE, MetaStorageInfoImpl.TYPE, new MetaStorageInfoSerializationFactory(messageFactory));
        registry.registerFactory(ReadValidatedNodesCommandImpl.GROUP_TYPE, ReadValidatedNodesCommandImpl.TYPE, new ReadValidatedNodesCommandSerializationFactory(messageFactory));
        registry.registerFactory(InitErrorMessageImpl.GROUP_TYPE, InitErrorMessageImpl.TYPE, new InitErrorMessageSerializationFactory(messageFactory));
        registry.registerFactory(CmgInitMessageImpl.GROUP_TYPE, CmgInitMessageImpl.TYPE, new CmgInitMessageSerializationFactory(messageFactory));
        registry.registerFactory(ClusterTagImpl.GROUP_TYPE, ClusterTagImpl.TYPE, new ClusterTagSerializationFactory(messageFactory));
        registry.registerFactory(CancelInitMessageImpl.GROUP_TYPE, CancelInitMessageImpl.TYPE, new CancelInitMessageSerializationFactory(messageFactory));
        registry.registerFactory(ReadMetaStorageInfoCommandImpl.GROUP_TYPE, ReadMetaStorageInfoCommandImpl.TYPE, new ReadMetaStorageInfoCommandSerializationFactory(messageFactory));
        registry.registerFactory(RefuseJoinMessageImpl.GROUP_TYPE, RefuseJoinMessageImpl.TYPE, new RefuseJoinMessageSerializationFactory(messageFactory));
        registry.registerFactory(ClusterStateImpl.GROUP_TYPE, ClusterStateImpl.TYPE, new ClusterStateSerializationFactory(messageFactory));
        registry.registerFactory(ChangeMetaStorageInfoCommandImpl.GROUP_TYPE, ChangeMetaStorageInfoCommandImpl.TYPE, new ChangeMetaStorageInfoCommandSerializationFactory(messageFactory));
        registry.registerFactory(ReadStateCommandImpl.GROUP_TYPE, ReadStateCommandImpl.TYPE, new ReadStateCommandSerializationFactory(messageFactory));
        registry.registerFactory(ReadLogicalTopologyCommandImpl.GROUP_TYPE, ReadLogicalTopologyCommandImpl.TYPE, new ReadLogicalTopologyCommandSerializationFactory(messageFactory));
        registry.registerFactory(SuccessResponseMessageImpl.GROUP_TYPE, SuccessResponseMessageImpl.TYPE, new SuccessResponseMessageSerializationFactory(messageFactory));
        registry.registerFactory(InitCompleteMessageImpl.GROUP_TYPE, InitCompleteMessageImpl.TYPE, new InitCompleteMessageSerializationFactory(messageFactory));
        registry.registerFactory(NodesLeaveCommandImpl.GROUP_TYPE, NodesLeaveCommandImpl.TYPE, new NodesLeaveCommandSerializationFactory(messageFactory));
        registry.registerFactory(ClusterStateMessageImpl.GROUP_TYPE, ClusterStateMessageImpl.TYPE, new ClusterStateMessageSerializationFactory(messageFactory));
        registry.registerFactory(JoinRequestCommandImpl.GROUP_TYPE, JoinRequestCommandImpl.TYPE, new JoinRequestCommandSerializationFactory(messageFactory));
    }
}
