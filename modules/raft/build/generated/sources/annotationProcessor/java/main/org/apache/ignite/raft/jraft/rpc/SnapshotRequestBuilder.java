package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface SnapshotRequestBuilder {
    SnapshotRequestBuilder forced(boolean forced);

    boolean forced();

    SnapshotRequestBuilder groupId(String groupId);

    String groupId();

    SnapshotRequestBuilder peerId(String peerId);

    String peerId();

    CliRequests.SnapshotRequest build();
}
