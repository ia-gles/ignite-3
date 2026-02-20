package org.apache.ignite.internal.metrics.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class MetricDisableRequestImpl implements MetricDisableRequest, Cloneable {
    public static final short GROUP_TYPE = 16;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final String sourceName;

    private MetricDisableRequestImpl(String sourceName) {
        this.sourceName = sourceName;
    }

    @Override
    public String sourceName() {
        return sourceName;
    }

    @Override
    public MessageSerializer serializer() {
        return MetricDisableRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetricDisableRequestImpl.class, this);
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
        var otherMessage = (MetricDisableRequestImpl)other;
        return Objects.equals(this.sourceName, otherMessage.sourceName);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.sourceName);
        return result;
    }

    @Override
    public MetricDisableRequestImpl clone() {
        try {
            return (MetricDisableRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetricDisableRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements MetricDisableRequestBuilder {
        private String sourceName;

        @Override
        public MetricDisableRequestBuilder sourceName(String sourceName) {
            Objects.requireNonNull(sourceName, "sourceName is not marked @Nullable");
            this.sourceName = sourceName;
            return this;
        }

        @Override
        public String sourceName() {
            return sourceName;
        }

        @Override
        public MetricDisableRequest build() {
            return new MetricDisableRequestImpl(Objects.requireNonNull(sourceName, "sourceName is not marked @Nullable"));
        }
    }
}
