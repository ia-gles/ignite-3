package org.apache.ignite.internal.tx.message;

import java.lang.String;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TxFinishResponseBuilder {
    TxFinishResponseBuilder errorMessage(@Nullable String errorMessage);

    @Nullable String errorMessage();

    TxFinishResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxFinishResponse build();
}
