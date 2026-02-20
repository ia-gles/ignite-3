package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Integer;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface WriteIntentSwitchCommandV2Builder {
    WriteIntentSwitchCommandV2Builder commit(boolean commit);

    boolean commit();

    WriteIntentSwitchCommandV2Builder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    WriteIntentSwitchCommandV2Builder full(boolean full);

    boolean full();

    WriteIntentSwitchCommandV2Builder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    WriteIntentSwitchCommandV2Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    WriteIntentSwitchCommandV2Builder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    WriteIntentSwitchCommandV2Builder tableIds(Set<Integer> tableIds);

    Set<Integer> tableIds();

    WriteIntentSwitchCommandV2Builder txId(UUID txId);

    UUID txId();

    WriteIntentSwitchCommandV2 build();
}
