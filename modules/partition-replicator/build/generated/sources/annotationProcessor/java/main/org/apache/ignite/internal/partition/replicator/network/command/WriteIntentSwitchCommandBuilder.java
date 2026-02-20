package org.apache.ignite.internal.partition.replicator.network.command;

import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface WriteIntentSwitchCommandBuilder {
    WriteIntentSwitchCommandBuilder commit(boolean commit);

    boolean commit();

    WriteIntentSwitchCommandBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    WriteIntentSwitchCommandBuilder full(boolean full);

    boolean full();

    WriteIntentSwitchCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    WriteIntentSwitchCommandBuilder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    WriteIntentSwitchCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    WriteIntentSwitchCommandBuilder txId(UUID txId);

    UUID txId();

    WriteIntentSwitchCommand build();
}
