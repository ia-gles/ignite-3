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

public class GetRangeCommandImpl implements GetRangeCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 60;

    @IgniteToStringInclude
    private final int batchSize;

    @IgniteToStringInclude
    private final boolean includeTombstones;

    @IgniteToStringInclude
    private final ByteBuffer keyFrom;

    @IgniteToStringInclude
    private final ByteBuffer keyTo;

    @IgniteToStringInclude
    private final byte[] previousKey;

    @IgniteToStringInclude
    private final long revUpperBound;

    private GetRangeCommandImpl(int batchSize, boolean includeTombstones, ByteBuffer keyFrom,
            ByteBuffer keyTo, byte[] previousKey, long revUpperBound) {
        this.batchSize = batchSize;
        this.includeTombstones = includeTombstones;
        this.keyFrom = keyFrom;
        this.keyTo = keyTo;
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
    public ByteBuffer keyFrom() {
        return keyFrom;
    }

    @Override
    public ByteBuffer keyTo() {
        return keyTo;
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
        return GetRangeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetRangeCommandImpl.class, this);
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
        var otherMessage = (GetRangeCommandImpl)other;
        return Objects.equals(this.keyFrom, otherMessage.keyFrom) && Objects.equals(this.keyTo, otherMessage.keyTo) && Arrays.equals(this.previousKey, otherMessage.previousKey) && this.batchSize == otherMessage.batchSize && this.includeTombstones == otherMessage.includeTombstones && this.revUpperBound == otherMessage.revUpperBound;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.batchSize, this.includeTombstones, this.revUpperBound, this.keyFrom, this.keyTo);
        result = 31 * result + Arrays.hashCode(this.previousKey);
        return result;
    }

    @Override
    public GetRangeCommandImpl clone() {
        try {
            return (GetRangeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetRangeCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetRangeCommandBuilder {
        private int batchSize;

        private boolean includeTombstones;

        private ByteBuffer keyFrom;

        private ByteBuffer keyTo;

        private byte[] previousKey;

        private long revUpperBound;

        @Override
        public GetRangeCommandBuilder batchSize(int batchSize) {
            this.batchSize = batchSize;
            return this;
        }

        @Override
        public GetRangeCommandBuilder includeTombstones(boolean includeTombstones) {
            this.includeTombstones = includeTombstones;
            return this;
        }

        @Override
        public GetRangeCommandBuilder keyFrom(ByteBuffer keyFrom) {
            Objects.requireNonNull(keyFrom, "keyFrom is not marked @Nullable");
            this.keyFrom = keyFrom;
            return this;
        }

        @Override
        public GetRangeCommandBuilder keyTo(ByteBuffer keyTo) {
            this.keyTo = keyTo;
            return this;
        }

        @Override
        public GetRangeCommandBuilder previousKey(byte[] previousKey) {
            this.previousKey = previousKey;
            return this;
        }

        @Override
        public GetRangeCommandBuilder revUpperBound(long revUpperBound) {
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
        public ByteBuffer keyFrom() {
            return keyFrom;
        }

        @Override
        public ByteBuffer keyTo() {
            return keyTo;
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
        public GetRangeCommand build() {
            return new GetRangeCommandImpl(batchSize, includeTombstones, Objects.requireNonNull(keyFrom, "keyFrom is not marked @Nullable"), keyTo, previousKey, revUpperBound);
        }
    }
}
