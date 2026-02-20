package org.apache.ignite.internal.metrics.message;

import java.lang.Throwable;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface MetricSourcesResponseBuilder {
    MetricSourcesResponseBuilder sources(@Nullable Collection<MetricSourceDto> sources);

    @Nullable Collection<MetricSourceDto> sources();

    MetricSourcesResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    MetricSourcesResponseBuilder sourcesByteArray(byte @Nullable [] sourcesByteArray);

    byte @Nullable [] sourcesByteArray();

    MetricSourcesResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    MetricSourcesResponse build();
}
