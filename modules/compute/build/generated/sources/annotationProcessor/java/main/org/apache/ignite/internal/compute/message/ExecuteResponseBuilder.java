package org.apache.ignite.internal.compute.message;

import java.lang.Throwable;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface ExecuteResponseBuilder {
    ExecuteResponseBuilder jobId(@Nullable UUID jobId);

    @Nullable UUID jobId();

    ExecuteResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    ExecuteResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    ExecuteResponse build();
}
