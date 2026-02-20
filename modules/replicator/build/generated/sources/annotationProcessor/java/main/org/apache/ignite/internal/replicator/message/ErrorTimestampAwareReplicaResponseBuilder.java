package org.apache.ignite.internal.replicator.message;

import java.lang.Object;
import java.lang.Throwable;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface ErrorTimestampAwareReplicaResponseBuilder {
    ErrorTimestampAwareReplicaResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    ErrorTimestampAwareReplicaResponseBuilder throwable(Throwable throwable);

    Throwable throwable();

    ErrorTimestampAwareReplicaResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ErrorTimestampAwareReplicaResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    ErrorTimestampAwareReplicaResponseBuilder throwableByteArray(byte[] throwableByteArray);

    byte[] throwableByteArray();

    ErrorTimestampAwareReplicaResponse build();
}
