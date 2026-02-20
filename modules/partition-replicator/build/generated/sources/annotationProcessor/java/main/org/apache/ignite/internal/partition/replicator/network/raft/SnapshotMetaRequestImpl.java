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

public class SnapshotMetaRequestImpl implements SnapshotMetaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final UUID id;

    private SnapshotMetaRequestImpl(UUID id) {
        this.id = id;
    }

    @Override
    public UUID id() {
        return id;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotMetaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotMetaRequestImpl.class, this);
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
        var otherMessage = (SnapshotMetaRequestImpl)other;
        return Objects.equals(this.id, otherMessage.id);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.id);
        return result;
    }

    @Override
    public SnapshotMetaRequestImpl clone() {
        try {
            return (SnapshotMetaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotMetaRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SnapshotMetaRequestBuilder {
        private UUID id;

        @Override
        public SnapshotMetaRequestBuilder id(UUID id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public UUID id() {
            return id;
        }

        @Override
        public SnapshotMetaRequest build() {
            return new SnapshotMetaRequestImpl(Objects.requireNonNull(id, "id is not marked @Nullable"));
        }
    }
}
