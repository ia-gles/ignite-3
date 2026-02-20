package org.apache.ignite.internal.lowwatermark.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class GetLowWatermarkRequestImpl implements GetLowWatermarkRequest, Cloneable {
    public static final short GROUP_TYPE = 13;

    public static final short TYPE = 0;

    private GetLowWatermarkRequestImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return GetLowWatermarkRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetLowWatermarkRequestImpl.class, this);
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
        return GetLowWatermarkRequestImpl.class.hashCode();
    }

    @Override
    public GetLowWatermarkRequestImpl clone() {
        try {
            return (GetLowWatermarkRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetLowWatermarkRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetLowWatermarkRequestBuilder {
        @Override
        public GetLowWatermarkRequest build() {
            return new GetLowWatermarkRequestImpl();
        }
    }
}
