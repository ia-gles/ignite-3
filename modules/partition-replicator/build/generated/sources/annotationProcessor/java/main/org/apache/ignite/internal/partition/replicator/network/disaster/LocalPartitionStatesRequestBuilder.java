package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Integer;
import java.util.Set;

public interface LocalPartitionStatesRequestBuilder {
    LocalPartitionStatesRequestBuilder catalogVersion(int catalogVersion);

    int catalogVersion();

    LocalPartitionStatesRequestBuilder partitionIds(Set<Integer> partitionIds);

    Set<Integer> partitionIds();

    LocalPartitionStatesRequestBuilder zoneIds(Set<Integer> zoneIds);

    Set<Integer> zoneIds();

    LocalPartitionStatesRequest build();
}
