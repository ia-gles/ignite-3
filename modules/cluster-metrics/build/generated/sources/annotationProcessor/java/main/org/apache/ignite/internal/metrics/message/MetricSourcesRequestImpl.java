package org.apache.ignite.internal.metrics.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class MetricSourcesRequestImpl implements MetricSourcesRequest, Cloneable {
    public static final short GROUP_TYPE = 16;

    public static final short TYPE = 4;

    private MetricSourcesRequestImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return MetricSourcesRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetricSourcesRequestImpl.class, this);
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
        return true;
    }

    @Override
    public int hashCode() {
        return MetricSourcesRequestImpl.class.hashCode();
    }

    @Override
    public MetricSourcesRequestImpl clone() {
        try {
            return (MetricSourcesRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetricSourcesRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements MetricSourcesRequestBuilder {
        @Override
        public MetricSourcesRequest build() {
            return new MetricSourcesRequestImpl();
        }
    }
}
