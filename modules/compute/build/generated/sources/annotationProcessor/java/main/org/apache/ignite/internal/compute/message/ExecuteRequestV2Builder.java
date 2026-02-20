package org.apache.ignite.internal.compute.message;

import java.lang.String;
import java.util.List;
import org.apache.ignite.internal.compute.ComputeJobDataHolder;
import org.apache.ignite.internal.compute.ExecutionOptions;
import org.apache.ignite.internal.compute.events.ComputeEventMetadataBuilder;
import org.jetbrains.annotations.Nullable;

public interface ExecuteRequestV2Builder {
    ExecuteRequestV2Builder deploymentUnits(List<DeploymentUnitMsg> deploymentUnits);

    List<DeploymentUnitMsg> deploymentUnits();

    ExecuteRequestV2Builder executeOptions(ExecutionOptions executeOptions);

    ExecutionOptions executeOptions();

    ExecuteRequestV2Builder input(@Nullable ComputeJobDataHolder input);

    @Nullable ComputeJobDataHolder input();

    ExecuteRequestV2Builder jobClassName(String jobClassName);

    String jobClassName();

    ExecuteRequestV2Builder metadataBuilder(ComputeEventMetadataBuilder metadataBuilder);

    ComputeEventMetadataBuilder metadataBuilder();

    ExecuteRequestV2Builder executeOptionsByteArray(byte[] executeOptionsByteArray);

    byte[] executeOptionsByteArray();

    ExecuteRequestV2Builder inputByteArray(byte @Nullable [] inputByteArray);

    byte @Nullable [] inputByteArray();

    ExecuteRequestV2Builder metadataBuilderByteArray(byte[] metadataBuilderByteArray);

    byte[] metadataBuilderByteArray();

    ExecuteRequestV2 build();
}
