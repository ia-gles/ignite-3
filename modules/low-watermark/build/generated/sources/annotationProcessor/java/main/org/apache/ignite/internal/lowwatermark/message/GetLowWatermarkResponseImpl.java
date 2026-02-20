package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetLowWatermarkResponseImpl implements GetLowWatermarkResponse, Cloneable {
    public static final short GROUP_TYPE = 13;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final long lowWatermark;

    private GetLowWatermarkResponseImpl(long lowWatermark) {
        this.lowWatermark = lowWatermark;
    }

    @Override
    public long lowWatermark() {
        return lowWatermark;
    }

    @Override
    public MessageSerializer serializer() {
        return GetLowWatermarkResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetLowWatermarkResponseImpl.class, this);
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
        var otherMessage = (GetLowWatermarkResponseImpl)other;
        return this.lowWatermark == otherMessage.lowWatermark;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.lowWatermark);
        return result;
    }

    @Override
    public GetLowWatermarkResponseImpl clone() {
        try {
            return (GetLowWatermarkResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetLowWatermarkResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetLowWatermarkResponseBuilder {
        private long lowWatermark;

        @Override
        public GetLowWatermarkResponseBuilder lowWatermark(long lowWatermark) {
            this.lowWatermark = lowWatermark;
            return this;
        }

        @Override
        public long lowWatermark() {
            return lowWatermark;
        }

        @Override
        public GetLowWatermarkResponse build() {
            return new GetLowWatermarkResponseImpl(lowWatermark);
        }
    }
}
