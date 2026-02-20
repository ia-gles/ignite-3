package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Boolean;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JobChangePriorityResponseImpl implements JobChangePriorityResponse, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final Boolean result;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private JobChangePriorityResponseImpl(Boolean result, Throwable throwable,
            byte[] throwableByteArray) {
        this.result = result;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    @Override
    public Boolean result() {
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
        return JobChangePriorityResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobChangePriorityResponseImpl.class, this);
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
        var otherMessage = (JobChangePriorityResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.throwable);
        return result;
    }

    @Override
    public JobChangePriorityResponseImpl clone() {
        try {
            return (JobChangePriorityResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobChangePriorityResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements JobChangePriorityResponseBuilder {
        private Boolean result;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public JobChangePriorityResponseBuilder result(Boolean result) {
            this.result = result;
            return this;
        }

        @Override
        public JobChangePriorityResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public JobChangePriorityResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public Boolean result() {
            return result;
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
        public JobChangePriorityResponse build() {
            return new JobChangePriorityResponseImpl(result, throwable, throwableByteArray);
        }
    }
}
