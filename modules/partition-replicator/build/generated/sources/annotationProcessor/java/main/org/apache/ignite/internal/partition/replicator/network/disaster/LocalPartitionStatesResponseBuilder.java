package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.util.List;

public interface LocalPartitionStatesResponseBuilder {
    LocalPartitionStatesResponseBuilder states(List<LocalPartitionStateMessage> states);

    List<LocalPartitionStateMessage> states();

    LocalPartitionStatesResponse build();
}
