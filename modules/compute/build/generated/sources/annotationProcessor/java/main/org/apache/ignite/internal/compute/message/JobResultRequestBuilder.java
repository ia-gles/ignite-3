package org.apache.ignite.internal.compute.message;

import java.util.UUID;

public interface JobResultRequestBuilder {
    JobResultRequestBuilder jobId(UUID jobId);

    UUID jobId();

    JobResultRequest build();
}
