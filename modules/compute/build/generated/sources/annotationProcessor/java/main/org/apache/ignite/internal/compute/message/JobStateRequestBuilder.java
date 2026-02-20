package org.apache.ignite.internal.compute.message;

import java.util.UUID;

public interface JobStateRequestBuilder {
    JobStateRequestBuilder jobId(UUID jobId);

    UUID jobId();

    JobStateRequest build();
}
