package org.apache.ignite.internal.compute.message;

import java.lang.Throwable;
import org.apache.ignite.compute.JobState;
import org.jetbrains.annotations.Nullable;

public interface JobStateResponseBuilder {
    JobStateResponseBuilder state(@Nullable JobState state);

    @Nullable JobState state();

    JobStateResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    JobStateResponseBuilder stateByteArray(byte @Nullable [] stateByteArray);

    byte @Nullable [] stateByteArray();

    JobStateResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    JobStateResponse build();
}
