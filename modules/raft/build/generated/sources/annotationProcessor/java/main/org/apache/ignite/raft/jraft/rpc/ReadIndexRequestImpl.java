package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteStringifier;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tostring.SizeOnlyStringifier;

public class ReadIndexRequestImpl implements RpcRequests.ReadIndexRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3012;

    @IgniteStringifier(
            name = "entriesList.size",
            value = SizeOnlyStringifier.class
    )
    private final List<ByteBuffer> entriesList;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String peerId;

    @IgniteToStringInclude
    private final String serverId;

    private ReadIndexRequestImpl(List<ByteBuffer> entriesList, String groupId, String peerId,
            String serverId) {
        this.entriesList = entriesList;
        this.groupId = groupId;
        this.peerId = peerId;
        this.serverId = serverId;
    }

    @Override
    public List<ByteBuffer> entriesList() {
        return entriesList;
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
    public MessageSerializer serializer() {
        return ReadIndexRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadIndexRequestImpl.class, this);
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
        var otherMessage = (ReadIndexRequestImpl)other;
        return Objects.equals(this.entriesList, otherMessage.entriesList) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.peerId, otherMessage.peerId) && Objects.equals(this.serverId, otherMessage.serverId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.entriesList, this.groupId, this.peerId, this.serverId);
        return result;
    }

    @Override
    public ReadIndexRequestImpl clone() {
        try {
            return (ReadIndexRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadIndexRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ReadIndexRequestBuilder {
        private List<ByteBuffer> entriesList;

        private String groupId;

        private String peerId;

        private String serverId;

        @Override
        public ReadIndexRequestBuilder entriesList(List<ByteBuffer> entriesList) {
            this.entriesList = entriesList;
            return this;
        }

        @Override
        public ReadIndexRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadIndexRequestBuilder peerId(String peerId) {
            this.peerId = peerId;
            return this;
        }

        @Override
        public ReadIndexRequestBuilder serverId(String serverId) {
            this.serverId = serverId;
            return this;
        }

        @Override
        public List<ByteBuffer> entriesList() {
            return entriesList;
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
        public RpcRequests.ReadIndexRequest build() {
            return new ReadIndexRequestImpl(entriesList, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), peerId, serverId);
        }
    }
}
