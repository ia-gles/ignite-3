package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class BinaryRowMessageImpl implements BinaryRowMessage, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 18;

    @IgniteToStringInclude
    private final ByteBuffer binaryTuple;

    @IgniteToStringInclude
    private final int schemaVersion;

    private BinaryRowMessageImpl(ByteBuffer binaryTuple, int schemaVersion) {
        this.binaryTuple = binaryTuple;
        this.schemaVersion = schemaVersion;
    }

    @Override
    public ByteBuffer binaryTuple() {
        return binaryTuple;
    }

    @Override
    public int schemaVersion() {
        return schemaVersion;
    }

    @Override
    public MessageSerializer serializer() {
        return BinaryRowMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(BinaryRowMessageImpl.class, this);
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
        var otherMessage = (BinaryRowMessageImpl)other;
        return Objects.equals(this.binaryTuple, otherMessage.binaryTuple) && this.schemaVersion == otherMessage.schemaVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.schemaVersion, this.binaryTuple);
        return result;
    }

    @Override
    public BinaryRowMessageImpl clone() {
        try {
            return (BinaryRowMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static BinaryRowMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements BinaryRowMessageBuilder {
        private ByteBuffer binaryTuple;

        private int schemaVersion;

        @Override
        public BinaryRowMessageBuilder binaryTuple(ByteBuffer binaryTuple) {
            Objects.requireNonNull(binaryTuple, "binaryTuple is not marked @Nullable");
            this.binaryTuple = binaryTuple;
            return this;
        }

        @Override
        public BinaryRowMessageBuilder schemaVersion(int schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        @Override
        public ByteBuffer binaryTuple() {
            return binaryTuple;
        }

        @Override
        public int schemaVersion() {
            return schemaVersion;
        }

        @Override
        public BinaryRowMessage build() {
            return new BinaryRowMessageImpl(Objects.requireNonNull(binaryTuple, "binaryTuple is not marked @Nullable"), schemaVersion);
        }
    }
}
