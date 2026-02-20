package org.apache.ignite.raft.jraft.entity;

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

public class FileImpl implements LocalStorageOutter.LocalSnapshotPbMeta.File, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2005;

    @IgniteToStringInclude
    private final LocalFileMetaOutter.LocalFileMeta meta;

    @IgniteToStringInclude
    private final String name;

    private FileImpl(LocalFileMetaOutter.LocalFileMeta meta, String name) {
        this.meta = meta;
        this.name = name;
    }

    @Override
    public LocalFileMetaOutter.LocalFileMeta meta() {
        return meta;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public MessageSerializer serializer() {
        return FileSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(FileImpl.class, this);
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
        var otherMessage = (FileImpl)other;
        return Objects.equals(this.meta, otherMessage.meta) && Objects.equals(this.name, otherMessage.name);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.meta, this.name);
        return result;
    }

    @Override
    public FileImpl clone() {
        try {
            return (FileImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static FileBuilder builder() {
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

    private static class Builder implements FileBuilder {
        private LocalFileMetaOutter.LocalFileMeta meta;

        private String name;

        @Override
        public FileBuilder meta(LocalFileMetaOutter.LocalFileMeta meta) {
            Objects.requireNonNull(meta, "meta is not marked @Nullable");
            this.meta = meta;
            return this;
        }

        @Override
        public FileBuilder name(String name) {
            Objects.requireNonNull(name, "name is not marked @Nullable");
            this.name = name;
            return this;
        }

        @Override
        public LocalFileMetaOutter.LocalFileMeta meta() {
            return meta;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public LocalStorageOutter.LocalSnapshotPbMeta.File build() {
            return new FileImpl(Objects.requireNonNull(meta, "meta is not marked @Nullable"), Objects.requireNonNull(name, "name is not marked @Nullable"));
        }
    }
}
