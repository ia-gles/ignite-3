package org.apache.ignite.internal.compute;

import org.apache.ignite.internal.compute.message.DeploymentUnitMsgBuilder;
import org.apache.ignite.internal.compute.message.DeploymentUnitMsgImpl;
import org.apache.ignite.internal.compute.message.ExecuteRequestBuilder;
import org.apache.ignite.internal.compute.message.ExecuteRequestImpl;
import org.apache.ignite.internal.compute.message.ExecuteRequestV2Builder;
import org.apache.ignite.internal.compute.message.ExecuteRequestV2Impl;
import org.apache.ignite.internal.compute.message.ExecuteResponseBuilder;
import org.apache.ignite.internal.compute.message.ExecuteResponseImpl;
import org.apache.ignite.internal.compute.message.JobCancelRequestBuilder;
import org.apache.ignite.internal.compute.message.JobCancelRequestImpl;
import org.apache.ignite.internal.compute.message.JobCancelResponseBuilder;
import org.apache.ignite.internal.compute.message.JobCancelResponseImpl;
import org.apache.ignite.internal.compute.message.JobChangePriorityRequestBuilder;
import org.apache.ignite.internal.compute.message.JobChangePriorityRequestImpl;
import org.apache.ignite.internal.compute.message.JobChangePriorityResponseBuilder;
import org.apache.ignite.internal.compute.message.JobChangePriorityResponseImpl;
import org.apache.ignite.internal.compute.message.JobResultRequestBuilder;
import org.apache.ignite.internal.compute.message.JobResultRequestImpl;
import org.apache.ignite.internal.compute.message.JobResultResponseBuilder;
import org.apache.ignite.internal.compute.message.JobResultResponseImpl;
import org.apache.ignite.internal.compute.message.JobStateRequestBuilder;
import org.apache.ignite.internal.compute.message.JobStateRequestImpl;
import org.apache.ignite.internal.compute.message.JobStateResponseBuilder;
import org.apache.ignite.internal.compute.message.JobStateResponseImpl;
import org.apache.ignite.internal.compute.message.JobStatesRequestBuilder;
import org.apache.ignite.internal.compute.message.JobStatesRequestImpl;
import org.apache.ignite.internal.compute.message.JobStatesResponseBuilder;
import org.apache.ignite.internal.compute.message.JobStatesResponseImpl;

public class ComputeMessagesFactory {
    public JobStateResponseBuilder jobStateResponse() {
        return JobStateResponseImpl.builder();
    }

    public JobResultResponseBuilder jobResultResponse() {
        return JobResultResponseImpl.builder();
    }

    public ExecuteResponseBuilder executeResponse() {
        return ExecuteResponseImpl.builder();
    }

    public ExecuteRequestV2Builder executeRequestV2() {
        return ExecuteRequestV2Impl.builder();
    }

    public DeploymentUnitMsgBuilder deploymentUnitMsg() {
        return DeploymentUnitMsgImpl.builder();
    }

    public JobChangePriorityRequestBuilder jobChangePriorityRequest() {
        return JobChangePriorityRequestImpl.builder();
    }

    public ExecuteRequestBuilder executeRequest() {
        return ExecuteRequestImpl.builder();
    }

    public JobStateRequestBuilder jobStateRequest() {
        return JobStateRequestImpl.builder();
    }

    public JobResultRequestBuilder jobResultRequest() {
        return JobResultRequestImpl.builder();
    }

    public JobStatesResponseBuilder jobStatesResponse() {
        return JobStatesResponseImpl.builder();
    }

    public JobChangePriorityResponseBuilder jobChangePriorityResponse() {
        return JobChangePriorityResponseImpl.builder();
    }

    public JobStatesRequestBuilder jobStatesRequest() {
        return JobStatesRequestImpl.builder();
    }

    public JobCancelRequestBuilder jobCancelRequest() {
        return JobCancelRequestImpl.builder();
    }

    public JobCancelResponseBuilder jobCancelResponse() {
        return JobCancelResponseImpl.builder();
    }
}
