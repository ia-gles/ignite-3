package org.apache.ignite.internal.replicator.message;

import java.lang.Object;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface TimestampAwareReplicaResponseBuilder {
    TimestampAwareReplicaResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    TimestampAwareReplicaResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TimestampAwareReplicaResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    TimestampAwareReplicaResponse build();
}
