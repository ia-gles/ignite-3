package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TimeoutNowRequestImpl implements RpcRequests.TimeoutNowRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3004;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String peerId;

    @IgniteToStringInclude
    private final String serverId;

    @IgniteToStringInclude
    private final long term;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private TimeoutNowRequestImpl(String groupId, String peerId, String serverId, long term,
            HybridTimestamp timestamp) {
        this.groupId = groupId;
        this.peerId = peerId;
        this.serverId = serverId;
        this.term = term;
        this.timestamp = timestamp;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public String peerId() {
        return peerId;
    }

    @Override
    public String serverId() {
        return serverId;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return TimeoutNowRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TimeoutNowRequestImpl.class, this);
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
        var otherMessage = (TimeoutNowRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.peerId, otherMessage.peerId) && Objects.equals(this.serverId, otherMessage.serverId) && Objects.equals(this.timestamp, otherMessage.timestamp) && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.term, this.groupId, this.peerId, this.serverId, this.timestamp);
        return result;
    }

    @Override
    public TimeoutNowRequestImpl clone() {
        try {
            return (TimeoutNowRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TimeoutNowRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TimeoutNowRequestBuilder {
        private String groupId;

        private String peerId;

        private String serverId;

        private long term;

        private HybridTimestamp timestamp;

        @Override
        public TimeoutNowRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public TimeoutNowRequestBuilder peerId(String peerId) {
            Objects.requireNonNull(peerId, "peerId is not marked @Nullable");
            this.peerId = peerId;
            return this;
        }

        @Override
        public TimeoutNowRequestBuilder serverId(String serverId) {
            Objects.requireNonNull(serverId, "serverId is not marked @Nullable");
            this.serverId = serverId;
            return this;
        }

        @Override
        public TimeoutNowRequestBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public TimeoutNowRequestBuilder timestamp(HybridTimestamp timestamp) {
            Objects.requireNonNull(timestamp, "timestamp is not marked @Nullable");
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public String peerId() {
            return peerId;
        }

        @Override
        public String serverId() {
            return serverId;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public RpcRequests.TimeoutNowRequest build() {
            return new TimeoutNowRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(peerId, "peerId is not marked @Nullable"), Objects.requireNonNull(serverId, "serverId is not marked @Nullable"), term, Objects.requireNonNull(timestamp, "timestamp is not marked @Nullable"));
        }
    }
}
