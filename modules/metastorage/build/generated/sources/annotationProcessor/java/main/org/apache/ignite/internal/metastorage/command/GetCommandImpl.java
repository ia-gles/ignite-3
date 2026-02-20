package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetCommandImpl implements GetCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 20;

    @IgniteToStringInclude
    private final ByteBuffer key;

    @IgniteToStringInclude
    private final long revision;

    private GetCommandImpl(ByteBuffer key, long revision) {
        this.key = key;
        this.revision = revision;
    }

    @Override
    public ByteBuffer key() {
        return key;
    }

    @Override
    public long revision() {
        return revision;
    }

    @Override
    public MessageSerializer serializer() {
        return GetCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetCommandImpl.class, this);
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
        var otherMessage = (GetCommandImpl)other;
        return Objects.equals(this.key, otherMessage.key) && this.revision == otherMessage.revision;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.revision, this.key);
        return result;
    }

    @Override
    public GetCommandImpl clone() {
        try {
            return (GetCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetCommandBuilder {
        private ByteBuffer key;

        private long revision;

        @Override
        public GetCommandBuilder key(ByteBuffer key) {
            Objects.requireNonNull(key, "key is not marked @Nullable");
            this.key = key;
            return this;
        }

        @Override
        public GetCommandBuilder revision(long revision) {
            this.revision = revision;
            return this;
        }

        @Override
        public ByteBuffer key() {
            return key;
        }

        @Override
        public long revision() {
            return revision;
        }

        @Override
        public GetCommand build() {
            return new GetCommandImpl(Objects.requireNonNull(key, "key is not marked @Nullable"), revision);
        }
    }
}
