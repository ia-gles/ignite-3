package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TransferLeaderRequestImpl implements CliRequests.TransferLeaderRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1008;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final String peerId;

    private TransferLeaderRequestImpl(String groupId, String leaderId, String peerId) {
        this.groupId = groupId;
        this.leaderId = leaderId;
        this.peerId = peerId;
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
    public String peerId() {
        return peerId;
    }

    @Override
    public MessageSerializer serializer() {
        return TransferLeaderRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TransferLeaderRequestImpl.class, this);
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
        var otherMessage = (TransferLeaderRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.leaderId, otherMessage.leaderId) && Objects.equals(this.peerId, otherMessage.peerId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.leaderId, this.peerId);
        return result;
    }

    @Override
    public TransferLeaderRequestImpl clone() {
        try {
            return (TransferLeaderRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TransferLeaderRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TransferLeaderRequestBuilder {
        private String groupId;

        private String leaderId;

        private String peerId;

        @Override
        public TransferLeaderRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public TransferLeaderRequestBuilder leaderId(String leaderId) {
            Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable");
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public TransferLeaderRequestBuilder peerId(String peerId) {
            Objects.requireNonNull(peerId, "peerId is not marked @Nullable");
            this.peerId = peerId;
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
        public String peerId() {
            return peerId;
        }

        @Override
        public CliRequests.TransferLeaderRequest build() {
            return new TransferLeaderRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable"), Objects.requireNonNull(peerId, "peerId is not marked @Nullable"));
        }
    }
}
