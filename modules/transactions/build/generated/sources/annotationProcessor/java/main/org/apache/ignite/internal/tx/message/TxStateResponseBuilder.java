package org.apache.ignite.internal.tx.message;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TxStateResponseBuilder {
    TxStateResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxStateResponseBuilder txStateMeta(@Nullable TransactionMetaMessage txStateMeta);

    @Nullable TransactionMetaMessage txStateMeta();

    TxStateResponse build();
}
