package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SnapshotRequestImpl implements CliRequests.SnapshotRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1006;

    @IgniteToStringInclude
    private final boolean forced;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String peerId;

    private SnapshotRequestImpl(boolean forced, String groupId, String peerId) {
        this.forced = forced;
        this.groupId = groupId;
        this.peerId = peerId;
    }

    @Override
    public boolean forced() {
        return forced;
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
        return SnapshotRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotRequestImpl.class, this);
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
        var otherMessage = (SnapshotRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.peerId, otherMessage.peerId) && this.forced == otherMessage.forced;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.forced, this.groupId, this.peerId);
        return result;
    }

    @Override
    public SnapshotRequestImpl clone() {
        try {
            return (SnapshotRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SnapshotRequestBuilder {
        private boolean forced;

        private String groupId;

        private String peerId;

        @Override
        public SnapshotRequestBuilder forced(boolean forced) {
            this.forced = forced;
            return this;
        }

        @Override
        public SnapshotRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public SnapshotRequestBuilder peerId(String peerId) {
            Objects.requireNonNull(peerId, "peerId is not marked @Nullable");
            this.peerId = peerId;
            return this;
        }

        @Override
        public boolean forced() {
            return forced;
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
        public CliRequests.SnapshotRequest build() {
            return new SnapshotRequestImpl(forced, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(peerId, "peerId is not marked @Nullable"));
        }
    }
}
