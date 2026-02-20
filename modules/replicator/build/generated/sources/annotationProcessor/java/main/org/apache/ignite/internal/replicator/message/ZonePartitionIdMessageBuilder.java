package org.apache.ignite.internal.replicator.message;

public interface ZonePartitionIdMessageBuilder {
    ZonePartitionIdMessageBuilder partitionId(int partitionId);

    int partitionId();

    ZonePartitionIdMessageBuilder zoneId(int zoneId);

    int zoneId();

    ZonePartitionIdMessage build();
}
