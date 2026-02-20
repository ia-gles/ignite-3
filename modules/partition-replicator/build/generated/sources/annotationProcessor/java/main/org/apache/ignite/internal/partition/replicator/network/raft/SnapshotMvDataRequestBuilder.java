package org.apache.ignite.internal.partition.replicator.network.raft;

import java.util.UUID;

public interface SnapshotMvDataRequestBuilder {
    SnapshotMvDataRequestBuilder batchSizeHint(long batchSizeHint);

    long batchSizeHint();

    SnapshotMvDataRequestBuilder id(UUID id);

    UUID id();

    SnapshotMvDataRequest build();
}
