package org.apache.ignite.internal.metrics.message;

import it.unimi.dsi.fastutil.ints.IntSet;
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

public class MetricDisableResponseImpl implements MetricDisableResponse, Cloneable {
    public static final short GROUP_TYPE = 16;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private MetricDisableResponseImpl(Throwable throwable, byte[] throwableByteArray) {
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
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
        return MetricDisableResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetricDisableResponseImpl.class, this);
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
        var otherMessage = (MetricDisableResponseImpl)other;
        return Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.throwable);
        return result;
    }

    @Override
    public MetricDisableResponseImpl clone() {
        try {
            return (MetricDisableResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetricDisableResponseBuilder builder() {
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

    private static class Builder implements MetricDisableResponseBuilder {
        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public MetricDisableResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public MetricDisableResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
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
        public MetricDisableResponse build() {
            return new MetricDisableResponseImpl(throwable, throwableByteArray);
        }
    }
}
