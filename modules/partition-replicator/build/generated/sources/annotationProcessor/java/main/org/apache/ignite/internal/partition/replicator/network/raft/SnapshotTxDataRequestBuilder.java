package org.apache.ignite.internal.partition.replicator.network.raft;

import java.util.UUID;

public interface SnapshotTxDataRequestBuilder {
    SnapshotTxDataRequestBuilder id(UUID id);

    UUID id();

    SnapshotTxDataRequestBuilder maxTransactionsInBatch(int maxTransactionsInBatch);

    int maxTransactionsInBatch();

    SnapshotTxDataRequest build();
}
