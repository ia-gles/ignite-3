package org.apache.ignite.internal.partition.replicator.network.message;

public interface HasDataRequestBuilder {
    HasDataRequestBuilder partitionId(int partitionId);

    int partitionId();

    HasDataRequestBuilder tableId(int tableId);

    int tableId();

    HasDataRequest build();
}
