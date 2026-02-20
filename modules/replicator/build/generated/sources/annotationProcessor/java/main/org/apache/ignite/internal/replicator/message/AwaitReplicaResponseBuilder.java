package org.apache.ignite.internal.replicator.message;

import java.lang.Object;
import org.jetbrains.annotations.Nullable;

public interface AwaitReplicaResponseBuilder {
    AwaitReplicaResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    AwaitReplicaResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    AwaitReplicaResponse build();
}
