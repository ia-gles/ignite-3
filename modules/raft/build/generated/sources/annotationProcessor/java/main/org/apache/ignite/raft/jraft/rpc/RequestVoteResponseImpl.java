package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class RequestVoteResponseImpl implements RpcRequests.RequestVoteResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3007;

    @IgniteToStringInclude
    private final boolean granted;

    @IgniteToStringInclude
    private final long term;

    private RequestVoteResponseImpl(boolean granted, long term) {
        this.granted = granted;
        this.term = term;
    }

    @Override
    public boolean granted() {
        return granted;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public MessageSerializer serializer() {
        return RequestVoteResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RequestVoteResponseImpl.class, this);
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
        var otherMessage = (RequestVoteResponseImpl)other;
        return this.granted == otherMessage.granted && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.granted, this.term);
        return result;
    }

    @Override
    public RequestVoteResponseImpl clone() {
        try {
            return (RequestVoteResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RequestVoteResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RequestVoteResponseBuilder {
        private boolean granted;

        private long term;

        @Override
        public RequestVoteResponseBuilder granted(boolean granted) {
            this.granted = granted;
            return this;
        }

        @Override
        public RequestVoteResponseBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public boolean granted() {
            return granted;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public RpcRequests.RequestVoteResponse build() {
            return new RequestVoteResponseImpl(granted, term);
        }
    }
}
