package org.apache.ignite.internal.replicator.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ErrorTimestampAwareReplicaResponseImpl implements ErrorTimestampAwareReplicaResponse, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private Object result;

    private byte[] resultByteArray;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private ErrorTimestampAwareReplicaResponseImpl(Object result, byte[] resultByteArray,
            Throwable throwable, byte[] throwableByteArray, HybridTimestamp timestamp) {
        this.result = result;
        this.resultByteArray = resultByteArray;
        if (throwable == null && throwableByteArray == null) {
            throw new NullPointerException("throwable is not marked @Nullable");
        }
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
        this.timestamp = timestamp;
    }

    byte[] resultByteArray() {
        return resultByteArray;
    }

    @Override
    public Object result() {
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
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return ErrorTimestampAwareReplicaResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ErrorTimestampAwareReplicaResponseImpl.class, this);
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
        var otherMessage = (ErrorTimestampAwareReplicaResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.throwable, otherMessage.throwable) && Objects.equals(this.timestamp, otherMessage.timestamp);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.throwable, this.timestamp);
        return result;
    }

    @Override
    public ErrorTimestampAwareReplicaResponseImpl clone() {
        try {
            return (ErrorTimestampAwareReplicaResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ErrorTimestampAwareReplicaResponseBuilder builder() {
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

    private static class Builder implements ErrorTimestampAwareReplicaResponseBuilder {
        private Object result;

        private byte[] resultByteArray;

        private Throwable throwable;

        private byte[] throwableByteArray;

        private HybridTimestamp timestamp;

        @Override
        public ErrorTimestampAwareReplicaResponseBuilder result(Object result) {
            this.result = result;
            return this;
        }

        @Override
        public ErrorTimestampAwareReplicaResponseBuilder resultByteArray(byte[] resultByteArray) {
            this.resultByteArray = resultByteArray;
            return this;
        }

        @Override
        public ErrorTimestampAwareReplicaResponseBuilder throwable(Throwable throwable) {
            Objects.requireNonNull(throwable, "throwable is not marked @Nullable");
            this.throwable = throwable;
            return this;
        }

        @Override
        public ErrorTimestampAwareReplicaResponseBuilder throwableByteArray(
                byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public ErrorTimestampAwareReplicaResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public Object result() {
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
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public ErrorTimestampAwareReplicaResponse build() {
            return new ErrorTimestampAwareReplicaResponseImpl(result, resultByteArray, throwable, throwableByteArray, timestamp);
        }
    }
}
