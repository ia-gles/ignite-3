package org.apache.ignite.internal.compute.message;

import java.lang.Boolean;
import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface JobCancelResponseBuilder {
    JobCancelResponseBuilder result(@Nullable Boolean result);

    @Nullable Boolean result();

    JobCancelResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    JobCancelResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    JobCancelResponse build();
}
