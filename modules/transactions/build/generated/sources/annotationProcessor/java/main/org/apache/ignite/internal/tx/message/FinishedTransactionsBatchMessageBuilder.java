package org.apache.ignite.internal.tx.message;

import java.util.Collection;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface FinishedTransactionsBatchMessageBuilder {
    FinishedTransactionsBatchMessageBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    FinishedTransactionsBatchMessageBuilder transactions(Collection<UUID> transactions);

    Collection<UUID> transactions();

    FinishedTransactionsBatchMessage build();
}
