package org.apache.ignite.internal.compute.message;

import java.lang.Boolean;
import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface JobChangePriorityResponseBuilder {
    JobChangePriorityResponseBuilder result(@Nullable Boolean result);

    @Nullable Boolean result();

    JobChangePriorityResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    JobChangePriorityResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    JobChangePriorityResponse build();
}
