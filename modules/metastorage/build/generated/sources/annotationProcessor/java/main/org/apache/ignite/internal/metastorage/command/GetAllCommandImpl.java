package org.apache.ignite.internal.metastorage.command;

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

public class GetAllCommandImpl implements GetAllCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 30;

    @IgniteStringifier(
            name = "keys.size",
            value = SizeOnlyStringifier.class
    )
    private final List<ByteBuffer> keys;

    @IgniteToStringInclude
    private final long revision;

    private GetAllCommandImpl(List<ByteBuffer> keys, long revision) {
        this.keys = keys;
        this.revision = revision;
    }

    @Override
    public List<ByteBuffer> keys() {
        return keys;
    }

    @Override
    public long revision() {
        return revision;
    }

    @Override
    public MessageSerializer serializer() {
        return GetAllCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetAllCommandImpl.class, this);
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
        var otherMessage = (GetAllCommandImpl)other;
        return Objects.equals(this.keys, otherMessage.keys) && this.revision == otherMessage.revision;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.revision, this.keys);
        return result;
    }

    @Override
    public GetAllCommandImpl clone() {
        try {
            return (GetAllCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetAllCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetAllCommandBuilder {
        private List<ByteBuffer> keys;

        private long revision;

        @Override
        public GetAllCommandBuilder keys(List<ByteBuffer> keys) {
            Objects.requireNonNull(keys, "keys is not marked @Nullable");
            this.keys = keys;
            return this;
        }

        @Override
        public GetAllCommandBuilder revision(long revision) {
            this.revision = revision;
            return this;
        }

        @Override
        public List<ByteBuffer> keys() {
            return keys;
        }

        @Override
        public long revision() {
            return revision;
        }

        @Override
        public GetAllCommand build() {
            return new GetAllCommandImpl(Objects.requireNonNull(keys, "keys is not marked @Nullable"), revision);
        }
    }
}
