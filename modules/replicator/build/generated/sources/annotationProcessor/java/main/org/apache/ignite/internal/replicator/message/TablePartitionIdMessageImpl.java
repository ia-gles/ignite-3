package org.apache.ignite.internal.replicator.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TablePartitionIdMessageImpl implements TablePartitionIdMessage, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 42;

    @IgniteToStringInclude
    private final int partitionId;

    @IgniteToStringInclude
    private final int tableId;

    private TablePartitionIdMessageImpl(int partitionId, int tableId) {
        this.partitionId = partitionId;
        this.tableId = tableId;
    }

    @Override
    public int partitionId() {
        return partitionId;
    }

    @Override
    public int tableId() {
        return tableId;
    }

    @Override
    public MessageSerializer serializer() {
        return TablePartitionIdMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TablePartitionIdMessageImpl.class, this);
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
        var otherMessage = (TablePartitionIdMessageImpl)other;
        return this.partitionId == otherMessage.partitionId && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.partitionId, this.tableId);
        return result;
    }

    @Override
    public TablePartitionIdMessageImpl clone() {
        try {
            return (TablePartitionIdMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TablePartitionIdMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TablePartitionIdMessageBuilder {
        private int partitionId;

        private int tableId;

        @Override
        public TablePartitionIdMessageBuilder partitionId(int partitionId) {
            this.partitionId = partitionId;
            return this;
        }

        @Override
        public TablePartitionIdMessageBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public int partitionId() {
            return partitionId;
        }

        @Override
        public int tableId() {
            return tableId;
        }

        @Override
        public TablePartitionIdMessage build() {
            return new TablePartitionIdMessageImpl(partitionId, tableId);
        }
    }
}
