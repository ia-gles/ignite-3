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
import org.apache.ignite.internal.compute.events.ComputeEventMetadataBuilder;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ExecuteRequestV2Impl implements ExecuteRequestV2, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 13;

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

    @IgniteToStringInclude
    private ComputeEventMetadataBuilder metadataBuilder;

    private byte[] metadataBuilderByteArray;

    private ExecuteRequestV2Impl(List<DeploymentUnitMsg> deploymentUnits,
            ExecutionOptions executeOptions, byte[] executeOptionsByteArray,
            ComputeJobDataHolder input, byte[] inputByteArray, String jobClassName,
            ComputeEventMetadataBuilder metadataBuilder, byte[] metadataBuilderByteArray) {
        this.deploymentUnits = deploymentUnits;
        if (executeOptions == null && executeOptionsByteArray == null) {
            throw new NullPointerException("executeOptions is not marked @Nullable");
        }
        this.executeOptions = executeOptions;
        this.executeOptionsByteArray = executeOptionsByteArray;
        this.input = input;
        this.inputByteArray = inputByteArray;
        this.jobClassName = jobClassName;
        if (metadataBuilder == null && metadataBuilderByteArray == null) {
            throw new NullPointerException("metadataBuilder is not marked @Nullable");
        }
        this.metadataBuilder = metadataBuilder;
        this.metadataBuilderByteArray = metadataBuilderByteArray;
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

    byte[] metadataBuilderByteArray() {
        return metadataBuilderByteArray;
    }

    @Override
    public ComputeEventMetadataBuilder metadataBuilder() {
        return metadataBuilder;
    }

    @Override
    public MessageSerializer serializer() {
        return ExecuteRequestV2Serializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ExecuteRequestV2Impl.class, this);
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
        var otherMessage = (ExecuteRequestV2Impl)other;
        return Objects.equals(this.deploymentUnits, otherMessage.deploymentUnits) && Objects.equals(this.executeOptions, otherMessage.executeOptions) && Objects.equals(this.input, otherMessage.input) && Objects.equals(this.jobClassName, otherMessage.jobClassName) && Objects.equals(this.metadataBuilder, otherMessage.metadataBuilder);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.deploymentUnits, this.executeOptions, this.input, this.jobClassName, this.metadataBuilder);
        return result;
    }

    @Override
    public ExecuteRequestV2Impl clone() {
        try {
            return (ExecuteRequestV2Impl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ExecuteRequestV2Builder builder() {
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

        MarshalledObject metadataBuilderByteArraymo = marshaller.marshal(metadataBuilder);
        usedDescriptors.addAll(metadataBuilderByteArraymo.usedDescriptorIds());
        metadataBuilderByteArray = metadataBuilderByteArraymo.bytes();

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
        metadataBuilder = marshaller.unmarshal(metadataBuilderByteArray, descriptorsObj);
        metadataBuilderByteArray = null;
    }

    private static class Builder implements ExecuteRequestV2Builder {
        private List<DeploymentUnitMsg> deploymentUnits;

        private ExecutionOptions executeOptions;

        private byte[] executeOptionsByteArray;

        private ComputeJobDataHolder input;

        private byte[] inputByteArray;

        private String jobClassName;

        private ComputeEventMetadataBuilder metadataBuilder;

        private byte[] metadataBuilderByteArray;

        @Override
        public ExecuteRequestV2Builder deploymentUnits(List<DeploymentUnitMsg> deploymentUnits) {
            Objects.requireNonNull(deploymentUnits, "deploymentUnits is not marked @Nullable");
            this.deploymentUnits = deploymentUnits;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder executeOptions(ExecutionOptions executeOptions) {
            Objects.requireNonNull(executeOptions, "executeOptions is not marked @Nullable");
            this.executeOptions = executeOptions;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder executeOptionsByteArray(byte[] executeOptionsByteArray) {
            this.executeOptionsByteArray = executeOptionsByteArray;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder input(ComputeJobDataHolder input) {
            this.input = input;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder inputByteArray(byte[] inputByteArray) {
            this.inputByteArray = inputByteArray;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder jobClassName(String jobClassName) {
            Objects.requireNonNull(jobClassName, "jobClassName is not marked @Nullable");
            this.jobClassName = jobClassName;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder metadataBuilder(
                ComputeEventMetadataBuilder metadataBuilder) {
            Objects.requireNonNull(metadataBuilder, "metadataBuilder is not marked @Nullable");
            this.metadataBuilder = metadataBuilder;
            return this;
        }

        @Override
        public ExecuteRequestV2Builder metadataBuilderByteArray(byte[] metadataBuilderByteArray) {
            this.metadataBuilderByteArray = metadataBuilderByteArray;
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
        public ComputeEventMetadataBuilder metadataBuilder() {
            return metadataBuilder;
        }

        @Override
        public byte[] metadataBuilderByteArray() {
            return metadataBuilderByteArray;
        }

        @Override
        public ExecuteRequestV2 build() {
            return new ExecuteRequestV2Impl(Objects.requireNonNull(deploymentUnits, "deploymentUnits is not marked @Nullable"), executeOptions, executeOptionsByteArray, input, inputByteArray, Objects.requireNonNull(jobClassName, "jobClassName is not marked @Nullable"), metadataBuilder, metadataBuilderByteArray);
        }
    }
}
