package org.apache.ignite.internal.partition.replicator.network.raft;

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

public class SnapshotMetaResponseImpl implements SnapshotMetaResponse, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 11;

    @IgniteToStringInclude
    private final PartitionSnapshotMeta meta;

    private SnapshotMetaResponseImpl(PartitionSnapshotMeta meta) {
        this.meta = meta;
    }

    @Override
    public PartitionSnapshotMeta meta() {
        return meta;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotMetaResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotMetaResponseImpl.class, this);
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
        var otherMessage = (SnapshotMetaResponseImpl)other;
        return Objects.equals(this.meta, otherMessage.meta);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.meta);
        return result;
    }

    @Override
    public SnapshotMetaResponseImpl clone() {
        try {
            return (SnapshotMetaResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotMetaResponseBuilder builder() {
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

    private static class Builder implements SnapshotMetaResponseBuilder {
        private PartitionSnapshotMeta meta;

        @Override
        public SnapshotMetaResponseBuilder meta(PartitionSnapshotMeta meta) {
            Objects.requireNonNull(meta, "meta is not marked @Nullable");
            this.meta = meta;
            return this;
        }

        @Override
        public PartitionSnapshotMeta meta() {
            return meta;
        }

        @Override
        public SnapshotMetaResponse build() {
            return new SnapshotMetaResponseImpl(Objects.requireNonNull(meta, "meta is not marked @Nullable"));
        }
    }
}
