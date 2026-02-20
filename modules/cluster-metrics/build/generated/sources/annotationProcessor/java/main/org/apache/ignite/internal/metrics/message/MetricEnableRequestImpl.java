package org.apache.ignite.internal.metrics.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class MetricEnableRequestImpl implements MetricEnableRequest, Cloneable {
    public static final short GROUP_TYPE = 16;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final String sourceName;

    private MetricEnableRequestImpl(String sourceName) {
        this.sourceName = sourceName;
    }

    @Override
    public String sourceName() {
        return sourceName;
    }

    @Override
    public MessageSerializer serializer() {
        return MetricEnableRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetricEnableRequestImpl.class, this);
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
        var otherMessage = (MetricEnableRequestImpl)other;
        return Objects.equals(this.sourceName, otherMessage.sourceName);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.sourceName);
        return result;
    }

    @Override
    public MetricEnableRequestImpl clone() {
        try {
            return (MetricEnableRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetricEnableRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements MetricEnableRequestBuilder {
        private String sourceName;

        @Override
        public MetricEnableRequestBuilder sourceName(String sourceName) {
            Objects.requireNonNull(sourceName, "sourceName is not marked @Nullable");
            this.sourceName = sourceName;
            return this;
        }

        @Override
        public String sourceName() {
            return sourceName;
        }

        @Override
        public MetricEnableRequest build() {
            return new MetricEnableRequestImpl(Objects.requireNonNull(sourceName, "sourceName is not marked @Nullable"));
        }
    }
}
