package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.raft.jraft.entity.RaftOutter;

public class InstallSnapshotRequestImpl implements RpcRequests.InstallSnapshotRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3002;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final RaftOutter.SnapshotMeta meta;

    @IgniteToStringInclude
    private final String peerId;

    @IgniteToStringInclude
    private final String serverId;

    @IgniteToStringInclude
    private final long term;

    @IgniteToStringInclude
    private final String uri;

    private InstallSnapshotRequestImpl(String groupId, RaftOutter.SnapshotMeta meta, String peerId,
            String serverId, long term, String uri) {
        this.groupId = groupId;
        this.meta = meta;
        this.peerId = peerId;
        this.serverId = serverId;
        this.term = term;
        this.uri = uri;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public RaftOutter.SnapshotMeta meta() {
        return meta;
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
    public String uri() {
        return uri;
    }

    @Override
    public MessageSerializer serializer() {
        return InstallSnapshotRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InstallSnapshotRequestImpl.class, this);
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
        var otherMessage = (InstallSnapshotRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.meta, otherMessage.meta) && Objects.equals(this.peerId, otherMessage.peerId) && Objects.equals(this.serverId, otherMessage.serverId) && Objects.equals(this.uri, otherMessage.uri) && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.term, this.groupId, this.meta, this.peerId, this.serverId, this.uri);
        return result;
    }

    @Override
    public InstallSnapshotRequestImpl clone() {
        try {
            return (InstallSnapshotRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InstallSnapshotRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (meta != null) meta.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (meta != null) meta.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements InstallSnapshotRequestBuilder {
        private String groupId;

        private RaftOutter.SnapshotMeta meta;

        private String peerId;

        private String serverId;

        private long term;

        private String uri;

        @Override
        public InstallSnapshotRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public InstallSnapshotRequestBuilder meta(RaftOutter.SnapshotMeta meta) {
            Objects.requireNonNull(meta, "meta is not marked @Nullable");
            this.meta = meta;
            return this;
        }

        @Override
        public InstallSnapshotRequestBuilder peerId(String peerId) {
            Objects.requireNonNull(peerId, "peerId is not marked @Nullable");
            this.peerId = peerId;
            return this;
        }

        @Override
        public InstallSnapshotRequestBuilder serverId(String serverId) {
            Objects.requireNonNull(serverId, "serverId is not marked @Nullable");
            this.serverId = serverId;
            return this;
        }

        @Override
        public InstallSnapshotRequestBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public InstallSnapshotRequestBuilder uri(String uri) {
            Objects.requireNonNull(uri, "uri is not marked @Nullable");
            this.uri = uri;
            return this;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public RaftOutter.SnapshotMeta meta() {
            return meta;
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
        public String uri() {
            return uri;
        }

        @Override
        public RpcRequests.InstallSnapshotRequest build() {
            return new InstallSnapshotRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(meta, "meta is not marked @Nullable"), Objects.requireNonNull(peerId, "peerId is not marked @Nullable"), Objects.requireNonNull(serverId, "serverId is not marked @Nullable"), term, Objects.requireNonNull(uri, "uri is not marked @Nullable"));
        }
    }
}
