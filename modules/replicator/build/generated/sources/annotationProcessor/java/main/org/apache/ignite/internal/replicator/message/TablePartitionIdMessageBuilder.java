package org.apache.ignite.internal.replicator.message;

public interface TablePartitionIdMessageBuilder {
    TablePartitionIdMessageBuilder partitionId(int partitionId);

    int partitionId();

    TablePartitionIdMessageBuilder tableId(int tableId);

    int tableId();

    TablePartitionIdMessage build();
}
