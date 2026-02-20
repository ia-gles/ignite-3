package org.apache.ignite.raft.jraft.entity;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Arrays;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalFileMetaImpl implements LocalFileMetaOutter.LocalFileMeta, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2002;

    @IgniteToStringInclude
    private final String checksum;

    @IgniteToStringInclude
    private final int sourceNumber;

    @IgniteToStringInclude
    private final byte[] userMeta;

    private LocalFileMetaImpl(String checksum, int sourceNumber, byte[] userMeta) {
        this.checksum = checksum;
        this.sourceNumber = sourceNumber;
        this.userMeta = userMeta;
    }

    @Override
    public String checksum() {
        return checksum;
    }

    @Override
    public int sourceNumber() {
        return sourceNumber;
    }

    @Override
    public byte[] userMeta() {
        return userMeta;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalFileMetaSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalFileMetaImpl.class, this);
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
        var otherMessage = (LocalFileMetaImpl)other;
        return Objects.equals(this.checksum, otherMessage.checksum) && Arrays.equals(this.userMeta, otherMessage.userMeta) && this.sourceNumber == otherMessage.sourceNumber;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.sourceNumber, this.checksum);
        result = 31 * result + Arrays.hashCode(this.userMeta);
        return result;
    }

    @Override
    public LocalFileMetaImpl clone() {
        try {
            return (LocalFileMetaImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalFileMetaBuilder builder() {
        return new Builder();
    }

    private static class Builder implements LocalFileMetaBuilder {
        private String checksum;

        private int sourceNumber;

        private byte[] userMeta;

        @Override
        public LocalFileMetaBuilder checksum(String checksum) {
            this.checksum = checksum;
            return this;
        }

        @Override
        public LocalFileMetaBuilder sourceNumber(int sourceNumber) {
            this.sourceNumber = sourceNumber;
            return this;
        }

        @Override
        public LocalFileMetaBuilder userMeta(byte[] userMeta) {
            this.userMeta = userMeta;
            return this;
        }

        @Override
        public String checksum() {
            return checksum;
        }

        @Override
        public int sourceNumber() {
            return sourceNumber;
        }

        @Override
        public byte[] userMeta() {
            return userMeta;
        }

        @Override
        public LocalFileMetaOutter.LocalFileMeta build() {
            return new LocalFileMetaImpl(checksum, sourceNumber, userMeta);
        }
    }
}
