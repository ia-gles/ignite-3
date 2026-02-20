package org.apache.ignite.internal.compute.message;

import java.lang.Throwable;
import org.apache.ignite.internal.compute.ComputeJobDataHolder;
import org.jetbrains.annotations.Nullable;

public interface JobResultResponseBuilder {
    JobResultResponseBuilder result(@Nullable ComputeJobDataHolder result);

    @Nullable ComputeJobDataHolder result();

    JobResultResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    JobResultResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    JobResultResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    JobResultResponse build();
}
