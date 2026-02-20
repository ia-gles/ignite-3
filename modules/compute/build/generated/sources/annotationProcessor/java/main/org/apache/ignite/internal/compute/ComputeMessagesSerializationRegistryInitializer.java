package org.apache.ignite.internal.compute;

import java.lang.Override;
import org.apache.ignite.internal.compute.message.DeploymentUnitMsgImpl;
import org.apache.ignite.internal.compute.message.DeploymentUnitMsgSerializationFactory;
import org.apache.ignite.internal.compute.message.ExecuteRequestImpl;
import org.apache.ignite.internal.compute.message.ExecuteRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.ExecuteRequestV2Impl;
import org.apache.ignite.internal.compute.message.ExecuteRequestV2SerializationFactory;
import org.apache.ignite.internal.compute.message.ExecuteResponseImpl;
import org.apache.ignite.internal.compute.message.ExecuteResponseSerializationFactory;
import org.apache.ignite.internal.compute.message.JobCancelRequestImpl;
import org.apache.ignite.internal.compute.message.JobCancelRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.JobCancelResponseImpl;
import org.apache.ignite.internal.compute.message.JobCancelResponseSerializationFactory;
import org.apache.ignite.internal.compute.message.JobChangePriorityRequestImpl;
import org.apache.ignite.internal.compute.message.JobChangePriorityRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.JobChangePriorityResponseImpl;
import org.apache.ignite.internal.compute.message.JobChangePriorityResponseSerializationFactory;
import org.apache.ignite.internal.compute.message.JobResultRequestImpl;
import org.apache.ignite.internal.compute.message.JobResultRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.JobResultResponseImpl;
import org.apache.ignite.internal.compute.message.JobResultResponseSerializationFactory;
import org.apache.ignite.internal.compute.message.JobStateRequestImpl;
import org.apache.ignite.internal.compute.message.JobStateRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.JobStateResponseImpl;
import org.apache.ignite.internal.compute.message.JobStateResponseSerializationFactory;
import org.apache.ignite.internal.compute.message.JobStatesRequestImpl;
import org.apache.ignite.internal.compute.message.JobStatesRequestSerializationFactory;
import org.apache.ignite.internal.compute.message.JobStatesResponseImpl;
import org.apache.ignite.internal.compute.message.JobStatesResponseSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class ComputeMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new ComputeMessagesFactory();

        registry.registerFactory(JobStateResponseImpl.GROUP_TYPE, JobStateResponseImpl.TYPE, new JobStateResponseSerializationFactory(messageFactory));
        registry.registerFactory(JobResultResponseImpl.GROUP_TYPE, JobResultResponseImpl.TYPE, new JobResultResponseSerializationFactory(messageFactory));
        registry.registerFactory(ExecuteResponseImpl.GROUP_TYPE, ExecuteResponseImpl.TYPE, new ExecuteResponseSerializationFactory(messageFactory));
        registry.registerFactory(ExecuteRequestV2Impl.GROUP_TYPE, ExecuteRequestV2Impl.TYPE, new ExecuteRequestV2SerializationFactory(messageFactory));
        registry.registerFactory(DeploymentUnitMsgImpl.GROUP_TYPE, DeploymentUnitMsgImpl.TYPE, new DeploymentUnitMsgSerializationFactory(messageFactory));
        registry.registerFactory(JobChangePriorityRequestImpl.GROUP_TYPE, JobChangePriorityRequestImpl.TYPE, new JobChangePriorityRequestSerializationFactory(messageFactory));
        registry.registerFactory(ExecuteRequestImpl.GROUP_TYPE, ExecuteRequestImpl.TYPE, new ExecuteRequestSerializationFactory(messageFactory));
        registry.registerFactory(JobStateRequestImpl.GROUP_TYPE, JobStateRequestImpl.TYPE, new JobStateRequestSerializationFactory(messageFactory));
        registry.registerFactory(JobResultRequestImpl.GROUP_TYPE, JobResultRequestImpl.TYPE, new JobResultRequestSerializationFactory(messageFactory));
        registry.registerFactory(JobStatesResponseImpl.GROUP_TYPE, JobStatesResponseImpl.TYPE, new JobStatesResponseSerializationFactory(messageFactory));
        registry.registerFactory(JobChangePriorityResponseImpl.GROUP_TYPE, JobChangePriorityResponseImpl.TYPE, new JobChangePriorityResponseSerializationFactory(messageFactory));
        registry.registerFactory(JobStatesRequestImpl.GROUP_TYPE, JobStatesRequestImpl.TYPE, new JobStatesRequestSerializationFactory(messageFactory));
        registry.registerFactory(JobCancelRequestImpl.GROUP_TYPE, JobCancelRequestImpl.TYPE, new JobCancelRequestSerializationFactory(messageFactory));
        registry.registerFactory(JobCancelResponseImpl.GROUP_TYPE, JobCancelResponseImpl.TYPE, new JobCancelResponseSerializationFactory(messageFactory));
    }
}
