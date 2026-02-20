package org.apache.ignite.internal.tx.message;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TxCleanupMessageBuilder {
    TxCleanupMessageBuilder commit(boolean commit);

    boolean commit();

    TxCleanupMessageBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxCleanupMessageBuilder groups(@Nullable List<EnlistedPartitionGroupMessage> groups);

    @Nullable List<EnlistedPartitionGroupMessage> groups();

    TxCleanupMessageBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxCleanupMessageBuilder txId(UUID txId);

    UUID txId();

    TxCleanupMessage build();
}
