package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ExecuteResponseImpl implements ExecuteResponse, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final UUID jobId;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private ExecuteResponseImpl(UUID jobId, Throwable throwable, byte[] throwableByteArray) {
        this.jobId = jobId;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    @Override
    public UUID jobId() {
        return jobId;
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
        return ExecuteResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ExecuteResponseImpl.class, this);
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
        var otherMessage = (ExecuteResponseImpl)other;
        return Objects.equals(this.jobId, otherMessage.jobId) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.jobId, this.throwable);
        return result;
    }

    @Override
    public ExecuteResponseImpl clone() {
        try {
            return (ExecuteResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ExecuteResponseBuilder builder() {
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

    private static class Builder implements ExecuteResponseBuilder {
        private UUID jobId;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public ExecuteResponseBuilder jobId(UUID jobId) {
            this.jobId = jobId;
            return this;
        }

        @Override
        public ExecuteResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public ExecuteResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public UUID jobId() {
            return jobId;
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
        public ExecuteResponse build() {
            return new ExecuteResponseImpl(jobId, throwable, throwableByteArray);
        }
    }
}
