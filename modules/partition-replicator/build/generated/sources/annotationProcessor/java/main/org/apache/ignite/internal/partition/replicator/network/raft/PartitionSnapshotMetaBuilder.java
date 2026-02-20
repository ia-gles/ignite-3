package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Integer;
import java.lang.String;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface PartitionSnapshotMetaBuilder {
    PartitionSnapshotMetaBuilder cfgIndex(long cfgIndex);

    long cfgIndex();

    PartitionSnapshotMetaBuilder cfgTerm(long cfgTerm);

    long cfgTerm();

    PartitionSnapshotMetaBuilder lastIncludedIndex(long lastIncludedIndex);

    long lastIncludedIndex();

    PartitionSnapshotMetaBuilder lastIncludedTerm(long lastIncludedTerm);

    long lastIncludedTerm();

    PartitionSnapshotMetaBuilder learnersList(@Nullable Collection<String> learnersList);

    @Nullable Collection<String> learnersList();

    PartitionSnapshotMetaBuilder leaseStartTime(long leaseStartTime);

    long leaseStartTime();

    PartitionSnapshotMetaBuilder nextRowIdToBuildByIndexId(
            @Nullable Map<Integer, UUID> nextRowIdToBuildByIndexId);

    @Nullable Map<Integer, UUID> nextRowIdToBuildByIndexId();

    PartitionSnapshotMetaBuilder oldLearnersList(@Nullable Collection<String> oldLearnersList);

    @Nullable Collection<String> oldLearnersList();

    PartitionSnapshotMetaBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    PartitionSnapshotMetaBuilder peersList(@Nullable Collection<String> peersList);

    @Nullable Collection<String> peersList();

    PartitionSnapshotMetaBuilder primaryReplicaNodeId(@Nullable UUID primaryReplicaNodeId);

    @Nullable UUID primaryReplicaNodeId();

    PartitionSnapshotMetaBuilder primaryReplicaNodeName(@Nullable String primaryReplicaNodeName);

    @Nullable String primaryReplicaNodeName();

    PartitionSnapshotMetaBuilder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    PartitionSnapshotMeta build();
}
