package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.compute.ComputeJobDataHolder;
import org.apache.ignite.internal.compute.ExecutionOptions;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ExecuteRequestImpl implements ExecuteRequest, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final List<DeploymentUnitMsg> deploymentUnits;

    @IgniteToStringInclude
    private ExecutionOptions executeOptions;

    private byte[] executeOptionsByteArray;

    @IgniteToStringInclude
    private ComputeJobDataHolder input;

    private byte[] inputByteArray;

    @IgniteToStringInclude
    private final String jobClassName;

    private ExecuteRequestImpl(List<DeploymentUnitMsg> deploymentUnits,
            ExecutionOptions executeOptions, byte[] executeOptionsByteArray,
            ComputeJobDataHolder input, byte[] inputByteArray, String jobClassName) {
        this.deploymentUnits = deploymentUnits;
        if (executeOptions == null && executeOptionsByteArray == null) {
            throw new NullPointerException("executeOptions is not marked @Nullable");
        }
        this.executeOptions = executeOptions;
        this.executeOptionsByteArray = executeOptionsByteArray;
        this.input = input;
        this.inputByteArray = inputByteArray;
        this.jobClassName = jobClassName;
    }

    @Override
    public List<DeploymentUnitMsg> deploymentUnits() {
        return deploymentUnits;
    }

    byte[] executeOptionsByteArray() {
        return executeOptionsByteArray;
    }

    @Override
    public ExecutionOptions executeOptions() {
        return executeOptions;
    }

    byte[] inputByteArray() {
        return inputByteArray;
    }

    @Override
    public ComputeJobDataHolder input() {
        return input;
    }

    @Override
    public String jobClassName() {
        return jobClassName;
    }

    @Override
    public MessageSerializer serializer() {
        return ExecuteRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ExecuteRequestImpl.class, this);
    }

    @Override
    public short messageType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        var otherMessage = (ExecuteRequestImpl)other;
        return Objects.equals(this.deploymentUnits, otherMessage.deploymentUnits) && Objects.equals(this.executeOptions, otherMessage.executeOptions) && Objects.equals(this.input, otherMessage.input) && Objects.equals(this.jobClassName, otherMessage.jobClassName);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.deploymentUnits, this.executeOptions, this.input, this.jobClassName);
        return result;
    }

    @Override
    public ExecuteRequestImpl clone() {
        try {
            return (ExecuteRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ExecuteRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (deploymentUnits != null) {
            for (DeploymentUnitMsg obj : deploymentUnits) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

        MarshalledObject executeOptionsByteArraymo = marshaller.marshal(executeOptions);
        usedDescriptors.addAll(executeOptionsByteArraymo.usedDescriptorIds());
        executeOptionsByteArray = executeOptionsByteArraymo.bytes();

        MarshalledObject inputByteArraymo = marshaller.marshal(input);
        usedDescriptors.addAll(inputByteArraymo.usedDescriptorIds());
        inputByteArray = inputByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (deploymentUnits != null) {
            for (DeploymentUnitMsg obj : deploymentUnits) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

        executeOptions = marshaller.unmarshal(executeOptionsByteArray, descriptorsObj);
        executeOptionsByteArray = null;
        input = marshaller.unmarshal(inputByteArray, descriptorsObj);
        inputByteArray = null;
    }

    private static class Builder implements ExecuteRequestBuilder {
        private List<DeploymentUnitMsg> deploymentUnits;

        private ExecutionOptions executeOptions;

        private byte[] executeOptionsByteArray;

        private ComputeJobDataHolder input;

        private byte[] inputByteArray;

        private String jobClassName;

        @Override
        public ExecuteRequestBuilder deploymentUnits(List<DeploymentUnitMsg> deploymentUnits) {
            Objects.requireNonNull(deploymentUnits, "deploymentUnits is not marked @Nullable");
            this.deploymentUnits = deploymentUnits;
            return this;
        }

        @Override
        public ExecuteRequestBuilder executeOptions(ExecutionOptions executeOptions) {
            Objects.requireNonNull(executeOptions, "executeOptions is not marked @Nullable");
            this.executeOptions = executeOptions;
            return this;
        }

        @Override
        public ExecuteRequestBuilder executeOptionsByteArray(byte[] executeOptionsByteArray) {
            this.executeOptionsByteArray = executeOptionsByteArray;
            return this;
        }

        @Override
        public ExecuteRequestBuilder input(ComputeJobDataHolder input) {
            this.input = input;
            return this;
        }

        @Override
        public ExecuteRequestBuilder inputByteArray(byte[] inputByteArray) {
            this.inputByteArray = inputByteArray;
            return this;
        }

        @Override
        public ExecuteRequestBuilder jobClassName(String jobClassName) {
            Objects.requireNonNull(jobClassName, "jobClassName is not marked @Nullable");
            this.jobClassName = jobClassName;
            return this;
        }

        @Override
        public List<DeploymentUnitMsg> deploymentUnits() {
            return deploymentUnits;
        }

        @Override
        public ExecutionOptions executeOptions() {
            return executeOptions;
        }

        @Override
        public byte[] executeOptionsByteArray() {
            return executeOptionsByteArray;
        }

        @Override
        public ComputeJobDataHolder input() {
            return input;
        }

        @Override
        public byte[] inputByteArray() {
            return inputByteArray;
        }

        @Override
        public String jobClassName() {
            return jobClassName;
        }

        @Override
        public ExecuteRequest build() {
            return new ExecuteRequestImpl(Objects.requireNonNull(deploymentUnits, "deploymentUnits is not marked @Nullable"), executeOptions, executeOptionsByteArray, input, inputByteArray, Objects.requireNonNull(jobClassName, "jobClassName is not marked @Nullable"));
        }
    }
}
