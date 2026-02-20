package org.apache.ignite.internal.compute.message;

import java.util.UUID;

public interface JobChangePriorityRequestBuilder {
    JobChangePriorityRequestBuilder jobId(UUID jobId);

    UUID jobId();

    JobChangePriorityRequestBuilder priority(int priority);

    int priority();

    JobChangePriorityRequest build();
}
