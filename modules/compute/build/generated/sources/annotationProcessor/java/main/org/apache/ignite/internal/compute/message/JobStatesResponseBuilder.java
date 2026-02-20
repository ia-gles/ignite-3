package org.apache.ignite.internal.compute.message;

import java.lang.Throwable;
import java.util.Collection;
import org.apache.ignite.compute.JobState;
import org.jetbrains.annotations.Nullable;

public interface JobStatesResponseBuilder {
    JobStatesResponseBuilder states(@Nullable Collection<JobState> states);

    @Nullable Collection<JobState> states();

    JobStatesResponseBuilder throwable(@Nullable Throwable throwable);

    @Nullable Throwable throwable();

    JobStatesResponseBuilder statesByteArray(byte @Nullable [] statesByteArray);

    byte @Nullable [] statesByteArray();

    JobStatesResponseBuilder throwableByteArray(byte @Nullable [] throwableByteArray);

    byte @Nullable [] throwableByteArray();

    JobStatesResponse build();
}
