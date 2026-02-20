package org.apache.ignite.internal.partition.replicator.network.disaster;

import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;
import org.jetbrains.annotations.Nullable;

public interface LocalPartitionStateMessageBuilder {
    LocalPartitionStateMessageBuilder estimatedRows(long estimatedRows);

    long estimatedRows();

    LocalPartitionStateMessageBuilder logIndex(long logIndex);

    long logIndex();

    LocalPartitionStateMessageBuilder partitionId(@Nullable TablePartitionIdMessage partitionId);

    @Nullable TablePartitionIdMessage partitionId();

    LocalPartitionStateMessageBuilder state(LocalPartitionStateEnum state);

    LocalPartitionStateEnum state();

    LocalPartitionStateMessageBuilder zonePartitionId(
            @Nullable ZonePartitionIdMessage zonePartitionId);

    @Nullable ZonePartitionIdMessage zonePartitionId();

    LocalPartitionStateMessage build();
}
