package org.apache.ignite.internal.partition.replicator.network.command;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.jetbrains.annotations.Nullable;

public interface FinishTxCommandV1Builder {
    FinishTxCommandV1Builder commit(boolean commit);

    boolean commit();

    FinishTxCommandV1Builder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    FinishTxCommandV1Builder full(boolean full);

    boolean full();

    FinishTxCommandV1Builder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    FinishTxCommandV1Builder partitionIds(List<TablePartitionIdMessage> partitionIds);

    List<TablePartitionIdMessage> partitionIds();

    FinishTxCommandV1Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    FinishTxCommandV1Builder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    FinishTxCommandV1Builder txId(UUID txId);

    UUID txId();

    FinishTxCommandV1 build();
}
