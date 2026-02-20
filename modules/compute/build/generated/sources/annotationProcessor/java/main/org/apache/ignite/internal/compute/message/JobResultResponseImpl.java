package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import org.apache.ignite.internal.compute.ComputeJobDataHolder;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JobResultResponseImpl implements JobResultResponse, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private ComputeJobDataHolder result;

    private byte[] resultByteArray;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private JobResultResponseImpl(ComputeJobDataHolder result, byte[] resultByteArray,
            Throwable throwable, byte[] throwableByteArray) {
        this.result = result;
        this.resultByteArray = resultByteArray;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    byte[] resultByteArray() {
        return resultByteArray;
    }

    @Override
    public ComputeJobDataHolder result() {
        return result;
    }

    byte[] throwableByteArray() {
        return throwableByteArray;
    }

    @Override
    public Throwable throwable() {
        return throwable;
    }

    @Override
    public MessageSerializer serializer() {
        return JobResultResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobResultResponseImpl.class, this);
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
        var otherMessage = (JobResultResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.throwable);
        return result;
    }

    @Override
    public JobResultResponseImpl clone() {
        try {
            return (JobResultResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobResultResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject resultByteArraymo = marshaller.marshal(result);
        usedDescriptors.addAll(resultByteArraymo.usedDescriptorIds());
        resultByteArray = resultByteArraymo.bytes();

        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        result = marshaller.unmarshal(resultByteArray, descriptorsObj);
        resultByteArray = null;
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements JobResultResponseBuilder {
        private ComputeJobDataHolder result;

        private byte[] resultByteArray;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public JobResultResponseBuilder result(ComputeJobDataHolder result) {
            this.result = result;
            return this;
        }

        @Override
        public JobResultResponseBuilder resultByteArray(byte[] resultByteArray) {
            this.resultByteArray = resultByteArray;
            return this;
        }

        @Override
        public JobResultResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public JobResultResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public ComputeJobDataHolder result() {
            return result;
        }

        @Override
        public byte[] resultByteArray() {
            return resultByteArray;
        }

        @Override
        public Throwable throwable() {
            return throwable;
        }

        @Override
        public byte[] throwableByteArray() {
            return throwableByteArray;
        }

        @Override
        public JobResultResponse build() {
            return new JobResultResponseImpl(result, resultByteArray, throwable, throwableByteArray);
        }
    }
}
