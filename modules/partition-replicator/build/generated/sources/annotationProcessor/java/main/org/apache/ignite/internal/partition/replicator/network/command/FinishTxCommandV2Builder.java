package org.apache.ignite.internal.partition.replicator.network.command;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.tx.message.EnlistedPartitionGroupMessage;
import org.jetbrains.annotations.Nullable;

public interface FinishTxCommandV2Builder {
    FinishTxCommandV2Builder commit(boolean commit);

    boolean commit();

    FinishTxCommandV2Builder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    FinishTxCommandV2Builder full(boolean full);

    boolean full();

    FinishTxCommandV2Builder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    FinishTxCommandV2Builder partitions(List<EnlistedPartitionGroupMessage> partitions);

    List<EnlistedPartitionGroupMessage> partitions();

    FinishTxCommandV2Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    FinishTxCommandV2Builder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    FinishTxCommandV2Builder txId(UUID txId);

    UUID txId();

    FinishTxCommandV2 build();
}
