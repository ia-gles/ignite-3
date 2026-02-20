package org.apache.ignite.internal.metrics.message;

import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface MetricEnableResponseBuilder {
    MetricEnableResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    MetricEnableResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    MetricEnableResponse build();
}
