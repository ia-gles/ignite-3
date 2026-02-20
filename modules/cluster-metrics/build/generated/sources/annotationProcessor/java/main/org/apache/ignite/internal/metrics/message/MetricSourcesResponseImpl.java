package org.apache.ignite.internal.metrics.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class MetricSourcesResponseImpl implements MetricSourcesResponse, Cloneable {
    public static final short GROUP_TYPE = 16;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private Collection<MetricSourceDto> sources;

    private byte[] sourcesByteArray;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private MetricSourcesResponseImpl(Collection<MetricSourceDto> sources, byte[] sourcesByteArray,
            Throwable throwable, byte[] throwableByteArray) {
        this.sources = sources;
        this.sourcesByteArray = sourcesByteArray;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    byte[] sourcesByteArray() {
        return sourcesByteArray;
    }

    @Override
    public Collection<MetricSourceDto> sources() {
        return sources;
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
        return MetricSourcesResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetricSourcesResponseImpl.class, this);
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
        var otherMessage = (MetricSourcesResponseImpl)other;
        return Objects.equals(this.sources, otherMessage.sources) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.sources, this.throwable);
        return result;
    }

    @Override
    public MetricSourcesResponseImpl clone() {
        try {
            return (MetricSourcesResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetricSourcesResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject sourcesByteArraymo = marshaller.marshal(sources);
        usedDescriptors.addAll(sourcesByteArraymo.usedDescriptorIds());
        sourcesByteArray = sourcesByteArraymo.bytes();

        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        sources = marshaller.unmarshal(sourcesByteArray, descriptorsObj);
        sourcesByteArray = null;
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements MetricSourcesResponseBuilder {
        private Collection<MetricSourceDto> sources;

        private byte[] sourcesByteArray;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public MetricSourcesResponseBuilder sources(Collection<MetricSourceDto> sources) {
            this.sources = sources;
            return this;
        }

        @Override
        public MetricSourcesResponseBuilder sourcesByteArray(byte[] sourcesByteArray) {
            this.sourcesByteArray = sourcesByteArray;
            return this;
        }

        @Override
        public MetricSourcesResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public MetricSourcesResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public Collection<MetricSourceDto> sources() {
            return sources;
        }

        @Override
        public byte[] sourcesByteArray() {
            return sourcesByteArray;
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
        public MetricSourcesResponse build() {
            return new MetricSourcesResponseImpl(sources, sourcesByteArray, throwable, throwableByteArray);
        }
    }
}
