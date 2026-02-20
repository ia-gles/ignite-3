package org.apache.ignite.internal.compute.message;

import java.util.UUID;

public interface JobCancelRequestBuilder {
    JobCancelRequestBuilder jobId(UUID jobId);

    UUID jobId();

    JobCancelRequest build();
}
