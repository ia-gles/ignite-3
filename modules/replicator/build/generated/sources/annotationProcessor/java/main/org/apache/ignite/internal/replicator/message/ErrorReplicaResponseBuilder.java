package org.apache.ignite.internal.replicator.message;

import java.lang.Object;
import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface ErrorReplicaResponseBuilder {
    ErrorReplicaResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    ErrorReplicaResponseBuilder throwable(Throwable throwable);

    Throwable throwable();

    ErrorReplicaResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    ErrorReplicaResponseBuilder throwableByteArray(byte[] throwableByteArray);

    byte[] throwableByteArray();

    ErrorReplicaResponse build();
}
