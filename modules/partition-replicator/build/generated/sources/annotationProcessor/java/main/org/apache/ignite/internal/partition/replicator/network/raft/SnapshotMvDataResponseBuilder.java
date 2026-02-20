package org.apache.ignite.internal.partition.replicator.network.raft;

import java.util.List;

public interface SnapshotMvDataResponseBuilder {
    SnapshotMvDataResponseBuilder finish(boolean finish);

    boolean finish();

    SnapshotMvDataResponseBuilder rows(List<SnapshotMvDataResponse.ResponseEntry> rows);

    List<SnapshotMvDataResponse.ResponseEntry> rows();

    SnapshotMvDataResponse build();
}
