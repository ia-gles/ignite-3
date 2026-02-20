package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetPrefixCommandImpl implements GetPrefixCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 61;

    @IgniteToStringInclude
    private final int batchSize;

    @IgniteToStringInclude
    private final boolean includeTombstones;

    @IgniteToStringInclude
    private final ByteBuffer prefix;

    @IgniteToStringInclude
    private final byte[] previousKey;

    @IgniteToStringInclude
    private final long revUpperBound;

    private GetPrefixCommandImpl(int batchSize, boolean includeTombstones, ByteBuffer prefix,
            byte[] previousKey, long revUpperBound) {
        this.batchSize = batchSize;
        this.includeTombstones = includeTombstones;
        this.prefix = prefix;
        this.previousKey = previousKey;
        this.revUpperBound = revUpperBound;
    }

    @Override
    public int batchSize() {
        return batchSize;
    }

    @Override
    public boolean includeTombstones() {
        return includeTombstones;
    }

    @Override
    public ByteBuffer prefix() {
        return prefix;
    }

    @Override
    public byte[] previousKey() {
        return previousKey;
    }

    @Override
    public long revUpperBound() {
        return revUpperBound;
    }

    @Override
    public MessageSerializer serializer() {
        return GetPrefixCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetPrefixCommandImpl.class, this);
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
        var otherMessage = (GetPrefixCommandImpl)other;
        return Objects.equals(this.prefix, otherMessage.prefix) && Arrays.equals(this.previousKey, otherMessage.previousKey) && this.batchSize == otherMessage.batchSize && this.includeTombstones == otherMessage.includeTombstones && this.revUpperBound == otherMessage.revUpperBound;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.batchSize, this.includeTombstones, this.revUpperBound, this.prefix);
        result = 31 * result + Arrays.hashCode(this.previousKey);
        return result;
    }

    @Override
    public GetPrefixCommandImpl clone() {
        try {
            return (GetPrefixCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetPrefixCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetPrefixCommandBuilder {
        private int batchSize;

        private boolean includeTombstones;

        private ByteBuffer prefix;

        private byte[] previousKey;

        private long revUpperBound;

        @Override
        public GetPrefixCommandBuilder batchSize(int batchSize) {
            this.batchSize = batchSize;
            return this;
        }

        @Override
        public GetPrefixCommandBuilder includeTombstones(boolean includeTombstones) {
            this.includeTombstones = includeTombstones;
            return this;
        }

        @Override
        public GetPrefixCommandBuilder prefix(ByteBuffer prefix) {
            Objects.requireNonNull(prefix, "prefix is not marked @Nullable");
            this.prefix = prefix;
            return this;
        }

        @Override
        public GetPrefixCommandBuilder previousKey(byte[] previousKey) {
            this.previousKey = previousKey;
            return this;
        }

        @Override
        public GetPrefixCommandBuilder revUpperBound(long revUpperBound) {
            this.revUpperBound = revUpperBound;
            return this;
        }

        @Override
        public int batchSize() {
            return batchSize;
        }

        @Override
        public boolean includeTombstones() {
            return includeTombstones;
        }

        @Override
        public ByteBuffer prefix() {
            return prefix;
        }

        @Override
        public byte[] previousKey() {
            return previousKey;
        }

        @Override
        public long revUpperBound() {
            return revUpperBound;
        }

        @Override
        public GetPrefixCommand build() {
            return new GetPrefixCommandImpl(batchSize, includeTombstones, Objects.requireNonNull(prefix, "prefix is not marked @Nullable"), previousKey, revUpperBound);
        }
    }
}
