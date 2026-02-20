package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TimeoutNowResponseImpl implements RpcRequests.TimeoutNowResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3005;

    @IgniteToStringInclude
    private final boolean success;

    @IgniteToStringInclude
    private final long term;

    private TimeoutNowResponseImpl(boolean success, long term) {
        this.success = success;
        this.term = term;
    }

    @Override
    public boolean success() {
        return success;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public MessageSerializer serializer() {
        return TimeoutNowResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TimeoutNowResponseImpl.class, this);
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
        var otherMessage = (TimeoutNowResponseImpl)other;
        return this.success == otherMessage.success && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.success, this.term);
        return result;
    }

    @Override
    public TimeoutNowResponseImpl clone() {
        try {
            return (TimeoutNowResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TimeoutNowResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TimeoutNowResponseBuilder {
        private boolean success;

        private long term;

        @Override
        public TimeoutNowResponseBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        @Override
        public TimeoutNowResponseBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public boolean success() {
            return success;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public RpcRequests.TimeoutNowResponse build() {
            return new TimeoutNowResponseImpl(success, term);
        }
    }
}
