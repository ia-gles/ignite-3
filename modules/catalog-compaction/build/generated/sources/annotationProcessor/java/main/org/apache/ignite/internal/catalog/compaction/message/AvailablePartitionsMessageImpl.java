package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.BitSet;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class AvailablePartitionsMessageImpl implements AvailablePartitionsMessage, Cloneable {
    public static final short GROUP_TYPE = 14;

    public static final short TYPE = 40;

    @IgniteToStringInclude
    private final BitSet partitions;

    @IgniteToStringInclude
    private final int tableId;

    private AvailablePartitionsMessageImpl(BitSet partitions, int tableId) {
        this.partitions = partitions;
        this.tableId = tableId;
    }

    @Override
    public BitSet partitions() {
        return partitions;
    }

    @Override
    public int tableId() {
        return tableId;
    }

    @Override
    public MessageSerializer serializer() {
        return AvailablePartitionsMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(AvailablePartitionsMessageImpl.class, this);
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
        var otherMessage = (AvailablePartitionsMessageImpl)other;
        return Objects.equals(this.partitions, otherMessage.partitions) && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.tableId, this.partitions);
        return result;
    }

    @Override
    public AvailablePartitionsMessageImpl clone() {
        try {
            return (AvailablePartitionsMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static AvailablePartitionsMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements AvailablePartitionsMessageBuilder {
        private BitSet partitions;

        private int tableId;

        @Override
        public AvailablePartitionsMessageBuilder partitions(BitSet partitions) {
            Objects.requireNonNull(partitions, "partitions is not marked @Nullable");
            this.partitions = partitions;
            return this;
        }

        @Override
        public AvailablePartitionsMessageBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public BitSet partitions() {
            return partitions;
        }

        @Override
        public int tableId() {
            return tableId;
        }

        @Override
        public AvailablePartitionsMessage build() {
            return new AvailablePartitionsMessageImpl(Objects.requireNonNull(partitions, "partitions is not marked @Nullable"), tableId);
        }
    }
}
