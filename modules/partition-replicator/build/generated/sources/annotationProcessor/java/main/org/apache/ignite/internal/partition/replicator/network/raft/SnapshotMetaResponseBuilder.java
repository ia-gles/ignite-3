package org.apache.ignite.internal.partition.replicator.network.raft;

public interface SnapshotMetaResponseBuilder {
    SnapshotMetaResponseBuilder meta(PartitionSnapshotMeta meta);

    PartitionSnapshotMeta meta();

    SnapshotMetaResponse build();
}
