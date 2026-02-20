package org.apache.ignite.internal.replicator.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TimestampAwareReplicaResponseImpl implements TimestampAwareReplicaResponse, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private Object result;

    private byte[] resultByteArray;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private TimestampAwareReplicaResponseImpl(Object result, byte[] resultByteArray,
            HybridTimestamp timestamp) {
        this.result = result;
        this.resultByteArray = resultByteArray;
        this.timestamp = timestamp;
    }

    byte[] resultByteArray() {
        return resultByteArray;
    }

    @Override
    public Object result() {
        return result;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return TimestampAwareReplicaResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TimestampAwareReplicaResponseImpl.class, this);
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
        var otherMessage = (TimestampAwareReplicaResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.timestamp, otherMessage.timestamp);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.timestamp);
        return result;
    }

    @Override
    public TimestampAwareReplicaResponseImpl clone() {
        try {
            return (TimestampAwareReplicaResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TimestampAwareReplicaResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject resultByteArraymo = marshaller.marshal(result);
        usedDescriptors.addAll(resultByteArraymo.usedDescriptorIds());
        resultByteArray = resultByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        result = marshaller.unmarshal(resultByteArray, descriptorsObj);
        resultByteArray = null;
    }

    private static class Builder implements TimestampAwareReplicaResponseBuilder {
        private Object result;

        private byte[] resultByteArray;

        private HybridTimestamp timestamp;

        @Override
        public TimestampAwareReplicaResponseBuilder result(Object result) {
            this.result = result;
            return this;
        }

        @Override
        public TimestampAwareReplicaResponseBuilder resultByteArray(byte[] resultByteArray) {
            this.resultByteArray = resultByteArray;
            return this;
        }

        @Override
        public TimestampAwareReplicaResponseBuilder timestamp(HybridTimestamp timestamp) {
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
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TimestampAwareReplicaResponse build() {
            return new TimestampAwareReplicaResponseImpl(result, resultByteArray, timestamp);
        }
    }
}
