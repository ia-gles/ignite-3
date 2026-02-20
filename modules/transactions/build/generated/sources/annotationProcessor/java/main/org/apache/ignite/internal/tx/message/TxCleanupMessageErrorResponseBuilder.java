package org.apache.ignite.internal.tx.message;

import java.lang.Throwable;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TxCleanupMessageErrorResponseBuilder {
    TxCleanupMessageErrorResponseBuilder result(@Nullable CleanupReplicatedInfoMessage result);

    @Nullable CleanupReplicatedInfoMessage result();

    TxCleanupMessageErrorResponseBuilder throwable(Throwable throwable);

    Throwable throwable();

    TxCleanupMessageErrorResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxCleanupMessageErrorResponseBuilder txId(UUID txId);

    UUID txId();

    TxCleanupMessageErrorResponseBuilder throwableByteArray(byte[] throwableByteArray);

    byte[] throwableByteArray();

    TxCleanupMessageErrorResponse build();
}
