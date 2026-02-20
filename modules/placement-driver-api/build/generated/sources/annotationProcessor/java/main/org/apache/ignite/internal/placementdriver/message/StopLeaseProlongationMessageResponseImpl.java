package org.apache.ignite.internal.placementdriver.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class StopLeaseProlongationMessageResponseImpl implements StopLeaseProlongationMessageResponse, Cloneable {
    public static final short GROUP_TYPE = 11;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private final long deniedLeaseExpirationTimeLong;

    private StopLeaseProlongationMessageResponseImpl(long deniedLeaseExpirationTimeLong) {
        this.deniedLeaseExpirationTimeLong = deniedLeaseExpirationTimeLong;
    }

    @Override
    public long deniedLeaseExpirationTimeLong() {
        return deniedLeaseExpirationTimeLong;
    }

    @Override
    public MessageSerializer serializer() {
        return StopLeaseProlongationMessageResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StopLeaseProlongationMessageResponseImpl.class, this);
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
        var otherMessage = (StopLeaseProlongationMessageResponseImpl)other;
        return this.deniedLeaseExpirationTimeLong == otherMessage.deniedLeaseExpirationTimeLong;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.deniedLeaseExpirationTimeLong);
        return result;
    }

    @Override
    public StopLeaseProlongationMessageResponseImpl clone() {
        try {
            return (StopLeaseProlongationMessageResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StopLeaseProlongationMessageResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StopLeaseProlongationMessageResponseBuilder {
        private long deniedLeaseExpirationTimeLong;

        @Override
        public StopLeaseProlongationMessageResponseBuilder deniedLeaseExpirationTimeLong(
                long deniedLeaseExpirationTimeLong) {
            this.deniedLeaseExpirationTimeLong = deniedLeaseExpirationTimeLong;
            return this;
        }

        @Override
        public long deniedLeaseExpirationTimeLong() {
            return deniedLeaseExpirationTimeLong;
        }

        @Override
        public StopLeaseProlongationMessageResponse build() {
            return new StopLeaseProlongationMessageResponseImpl(deniedLeaseExpirationTimeLong);
        }
    }
}
