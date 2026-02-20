package org.apache.ignite.internal.partition.replicator.network.raft;

import java.util.UUID;

public interface SnapshotMetaRequestBuilder {
    SnapshotMetaRequestBuilder id(UUID id);

    UUID id();

    SnapshotMetaRequest build();
}
