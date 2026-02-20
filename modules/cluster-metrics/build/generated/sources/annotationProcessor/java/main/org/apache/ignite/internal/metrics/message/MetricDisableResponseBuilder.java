package org.apache.ignite.internal.metrics.message;

import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface MetricDisableResponseBuilder {
    MetricDisableResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    MetricDisableResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    MetricDisableResponse build();
}
