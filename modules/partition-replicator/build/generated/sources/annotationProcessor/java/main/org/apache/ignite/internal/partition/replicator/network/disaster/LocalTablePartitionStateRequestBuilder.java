package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.util.Set;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;

public interface LocalTablePartitionStateRequestBuilder {
    LocalTablePartitionStateRequestBuilder catalogVersion(int catalogVersion);

    int catalogVersion();

    LocalTablePartitionStateRequestBuilder zonePartitionIds(
            Set<ZonePartitionIdMessage> zonePartitionIds);

    Set<ZonePartitionIdMessage> zonePartitionIds();

    LocalTablePartitionStateRequest build();
}
