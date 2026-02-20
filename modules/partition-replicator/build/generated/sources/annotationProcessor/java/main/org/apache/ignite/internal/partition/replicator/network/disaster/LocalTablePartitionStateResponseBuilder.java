package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.util.Set;

public interface LocalTablePartitionStateResponseBuilder {
    LocalTablePartitionStateResponseBuilder states(Set<LocalTablePartitionStateMessage> states);

    Set<LocalTablePartitionStateMessage> states();

    LocalTablePartitionStateResponse build();
}
