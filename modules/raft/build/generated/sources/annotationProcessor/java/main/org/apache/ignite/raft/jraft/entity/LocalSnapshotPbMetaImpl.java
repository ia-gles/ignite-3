package org.apache.ignite.raft.jraft.entity;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalSnapshotPbMetaImpl implements LocalStorageOutter.LocalSnapshotPbMeta, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2004;

    @IgniteToStringInclude
    private final List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList;

    @IgniteToStringInclude
    private final RaftOutter.SnapshotMeta meta;

    private LocalSnapshotPbMetaImpl(List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList,
            RaftOutter.SnapshotMeta meta) {
        this.filesList = filesList;
        this.meta = meta;
    }

    @Override
    public List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList() {
        return filesList;
    }

    @Override
    public RaftOutter.SnapshotMeta meta() {
        return meta;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalSnapshotPbMetaSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalSnapshotPbMetaImpl.class, this);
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
        var otherMessage = (LocalSnapshotPbMetaImpl)other;
        return Objects.equals(this.filesList, otherMessage.filesList) && Objects.equals(this.meta, otherMessage.meta);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.filesList, this.meta);
        return result;
    }

    @Override
    public LocalSnapshotPbMetaImpl clone() {
        try {
            return (LocalSnapshotPbMetaImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalSnapshotPbMetaBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (filesList != null) {
            for (LocalStorageOutter.LocalSnapshotPbMeta.File obj : filesList) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

        if (meta != null) meta.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (filesList != null) {
            for (LocalStorageOutter.LocalSnapshotPbMeta.File obj : filesList) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

        if (meta != null) meta.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements LocalSnapshotPbMetaBuilder {
        private List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList;

        private RaftOutter.SnapshotMeta meta;

        @Override
        public LocalSnapshotPbMetaBuilder filesList(
                List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList) {
            Objects.requireNonNull(filesList, "filesList is not marked @Nullable");
            this.filesList = filesList;
            return this;
        }

        @Override
        public LocalSnapshotPbMetaBuilder meta(RaftOutter.SnapshotMeta meta) {
            this.meta = meta;
            return this;
        }

        @Override
        public List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList() {
            return filesList;
        }

        @Override
        public RaftOutter.SnapshotMeta meta() {
            return meta;
        }

        @Override
        public LocalStorageOutter.LocalSnapshotPbMeta build() {
            return new LocalSnapshotPbMetaImpl(Objects.requireNonNull(filesList, "filesList is not marked @Nullable"), meta);
        }
    }
}
