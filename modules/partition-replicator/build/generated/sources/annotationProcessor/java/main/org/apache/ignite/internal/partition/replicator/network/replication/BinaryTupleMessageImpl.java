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

public class BinaryTupleMessageImpl implements BinaryTupleMessage, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 17;

    @IgniteToStringInclude
    private final int elementCount;

    @IgniteToStringInclude
    private final ByteBuffer tuple;

    private BinaryTupleMessageImpl(int elementCount, ByteBuffer tuple) {
        this.elementCount = elementCount;
        this.tuple = tuple;
    }

    @Override
    public int elementCount() {
        return elementCount;
    }

    @Override
    public ByteBuffer tuple() {
        return tuple;
    }

    @Override
    public MessageSerializer serializer() {
        return BinaryTupleMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(BinaryTupleMessageImpl.class, this);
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
        var otherMessage = (BinaryTupleMessageImpl)other;
        return Objects.equals(this.tuple, otherMessage.tuple) && this.elementCount == otherMessage.elementCount;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.elementCount, this.tuple);
        return result;
    }

    @Override
    public BinaryTupleMessageImpl clone() {
        try {
            return (BinaryTupleMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static BinaryTupleMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements BinaryTupleMessageBuilder {
        private int elementCount;

        private ByteBuffer tuple;

        @Override
        public BinaryTupleMessageBuilder elementCount(int elementCount) {
            this.elementCount = elementCount;
            return this;
        }

        @Override
        public BinaryTupleMessageBuilder tuple(ByteBuffer tuple) {
            Objects.requireNonNull(tuple, "tuple is not marked @Nullable");
            this.tuple = tuple;
            return this;
        }

        @Override
        public int elementCount() {
            return elementCount;
        }

        @Override
        public ByteBuffer tuple() {
            return tuple;
        }

        @Override
        public BinaryTupleMessage build() {
            return new BinaryTupleMessageImpl(elementCount, Objects.requireNonNull(tuple, "tuple is not marked @Nullable"));
        }
    }
}
