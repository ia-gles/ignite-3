package org.apache.ignite.internal.tx.message;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TxCleanupMessageResponseBuilder {
    TxCleanupMessageResponseBuilder result(@Nullable CleanupReplicatedInfoMessage result);

    @Nullable CleanupReplicatedInfoMessage result();

    TxCleanupMessageResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxCleanupMessageResponse build();
}
