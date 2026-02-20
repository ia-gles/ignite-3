package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SnapshotMvDataRequestImpl implements SnapshotMvDataRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 12;

    @IgniteToStringInclude
    private final long batchSizeHint;

    @IgniteToStringInclude
    private final UUID id;

    private SnapshotMvDataRequestImpl(long batchSizeHint, UUID id) {
        this.batchSizeHint = batchSizeHint;
        this.id = id;
    }

    @Override
    public long batchSizeHint() {
        return batchSizeHint;
    }

    @Override
    public UUID id() {
        return id;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotMvDataRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotMvDataRequestImpl.class, this);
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
        var otherMessage = (SnapshotMvDataRequestImpl)other;
        return Objects.equals(this.id, otherMessage.id) && this.batchSizeHint == otherMessage.batchSizeHint;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.batchSizeHint, this.id);
        return result;
    }

    @Override
    public SnapshotMvDataRequestImpl clone() {
        try {
            return (SnapshotMvDataRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotMvDataRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SnapshotMvDataRequestBuilder {
        private long batchSizeHint;

        private UUID id;

        @Override
        public SnapshotMvDataRequestBuilder batchSizeHint(long batchSizeHint) {
            this.batchSizeHint = batchSizeHint;
            return this;
        }

        @Override
        public SnapshotMvDataRequestBuilder id(UUID id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public long batchSizeHint() {
            return batchSizeHint;
        }

        @Override
        public UUID id() {
            return id;
        }

        @Override
        public SnapshotMvDataRequest build() {
            return new SnapshotMvDataRequestImpl(batchSizeHint, Objects.requireNonNull(id, "id is not marked @Nullable"));
        }
    }
}
