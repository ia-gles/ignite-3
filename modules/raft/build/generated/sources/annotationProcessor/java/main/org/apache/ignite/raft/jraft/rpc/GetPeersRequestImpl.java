package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetPeersRequestImpl implements CliRequests.GetPeersRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1011;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final boolean onlyAlive;

    private GetPeersRequestImpl(String groupId, String leaderId, boolean onlyAlive) {
        this.groupId = groupId;
        this.leaderId = leaderId;
        this.onlyAlive = onlyAlive;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public String leaderId() {
        return leaderId;
    }

    @Override
    public boolean onlyAlive() {
        return onlyAlive;
    }

    @Override
    public MessageSerializer serializer() {
        return GetPeersRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetPeersRequestImpl.class, this);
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
        var otherMessage = (GetPeersRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.leaderId, otherMessage.leaderId) && this.onlyAlive == otherMessage.onlyAlive;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.onlyAlive, this.groupId, this.leaderId);
        return result;
    }

    @Override
    public GetPeersRequestImpl clone() {
        try {
            return (GetPeersRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetPeersRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetPeersRequestBuilder {
        private String groupId;

        private String leaderId;

        private boolean onlyAlive;

        @Override
        public GetPeersRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public GetPeersRequestBuilder leaderId(String leaderId) {
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public GetPeersRequestBuilder onlyAlive(boolean onlyAlive) {
            this.onlyAlive = onlyAlive;
            return this;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public String leaderId() {
            return leaderId;
        }

        @Override
        public boolean onlyAlive() {
            return onlyAlive;
        }

        @Override
        public CliRequests.GetPeersRequest build() {
            return new GetPeersRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), leaderId, onlyAlive);
        }
    }
}
