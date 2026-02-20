package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetLeaderResponseImpl implements CliRequests.GetLeaderResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1010;

    @IgniteToStringInclude
    private final long currentTerm;

    @IgniteToStringInclude
    private final String leaderId;

    private GetLeaderResponseImpl(long currentTerm, String leaderId) {
        this.currentTerm = currentTerm;
        this.leaderId = leaderId;
    }

    @Override
    public long currentTerm() {
        return currentTerm;
    }

    @Override
    public String leaderId() {
        return leaderId;
    }

    @Override
    public MessageSerializer serializer() {
        return GetLeaderResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetLeaderResponseImpl.class, this);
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
        var otherMessage = (GetLeaderResponseImpl)other;
        return Objects.equals(this.leaderId, otherMessage.leaderId) && this.currentTerm == otherMessage.currentTerm;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.currentTerm, this.leaderId);
        return result;
    }

    @Override
    public GetLeaderResponseImpl clone() {
        try {
            return (GetLeaderResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetLeaderResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetLeaderResponseBuilder {
        private long currentTerm;

        private String leaderId;

        @Override
        public GetLeaderResponseBuilder currentTerm(long currentTerm) {
            this.currentTerm = currentTerm;
            return this;
        }

        @Override
        public GetLeaderResponseBuilder leaderId(String leaderId) {
            Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable");
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public long currentTerm() {
            return currentTerm;
        }

        @Override
        public String leaderId() {
            return leaderId;
        }

        @Override
        public CliRequests.GetLeaderResponse build() {
            return new GetLeaderResponseImpl(currentTerm, Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable"));
        }
    }
}
