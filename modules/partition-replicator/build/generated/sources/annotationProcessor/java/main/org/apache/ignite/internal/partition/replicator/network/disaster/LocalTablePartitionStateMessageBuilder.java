package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Long;
import java.util.Map;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;

public interface LocalTablePartitionStateMessageBuilder {
    LocalTablePartitionStateMessageBuilder tablePartitionIdToEstimatedRowsMap(
            Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap);

    Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap();

    LocalTablePartitionStateMessage build();
}
