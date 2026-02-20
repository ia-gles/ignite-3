package org.apache.ignite.internal.replicator.message;

import java.lang.Object;
import org.jetbrains.annotations.Nullable;

public interface ReplicaResponseBuilder {
    ReplicaResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    ReplicaResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    ReplicaResponse build();
}
