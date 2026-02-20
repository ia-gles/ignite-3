package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetLeaderRequestImpl implements CliRequests.GetLeaderRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1009;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String peerId;

    private GetLeaderRequestImpl(String groupId, String peerId) {
        this.groupId = groupId;
        this.peerId = peerId;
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
    public MessageSerializer serializer() {
        return GetLeaderRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetLeaderRequestImpl.class, this);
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
        var otherMessage = (GetLeaderRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.peerId, otherMessage.peerId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.peerId);
        return result;
    }

    @Override
    public GetLeaderRequestImpl clone() {
        try {
            return (GetLeaderRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetLeaderRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetLeaderRequestBuilder {
        private String groupId;

        private String peerId;

        @Override
        public GetLeaderRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public GetLeaderRequestBuilder peerId(String peerId) {
            this.peerId = peerId;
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
        public CliRequests.GetLeaderRequest build() {
            return new GetLeaderRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), peerId);
        }
    }
}
