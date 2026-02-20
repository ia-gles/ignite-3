package org.apache.ignite.internal.compute.message;

import java.lang.String;
import java.util.List;
import org.apache.ignite.internal.compute.ComputeJobDataHolder;
import org.apache.ignite.internal.compute.ExecutionOptions;
import org.jetbrains.annotations.Nullable;

public interface ExecuteRequestBuilder {
    ExecuteRequestBuilder deploymentUnits(List<DeploymentUnitMsg> deploymentUnits);

    List<DeploymentUnitMsg> deploymentUnits();

    ExecuteRequestBuilder executeOptions(ExecutionOptions executeOptions);

    ExecutionOptions executeOptions();

    ExecuteRequestBuilder input(@Nullable ComputeJobDataHolder input);

    @Nullable ComputeJobDataHolder input();

    ExecuteRequestBuilder jobClassName(String jobClassName);

    String jobClassName();

    ExecuteRequestBuilder executeOptionsByteArray(byte[] executeOptionsByteArray);

    byte[] executeOptionsByteArray();

    ExecuteRequestBuilder inputByteArray(byte @Nullable [] inputByteArray);

    byte @Nullable [] inputByteArray();

    ExecuteRequest build();
}
