package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class HasDataRequestImpl implements HasDataRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final int partitionId;

    @IgniteToStringInclude
    private final int tableId;

    private HasDataRequestImpl(int partitionId, int tableId) {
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
        return HasDataRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(HasDataRequestImpl.class, this);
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
        var otherMessage = (HasDataRequestImpl)other;
        return this.partitionId == otherMessage.partitionId && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.partitionId, this.tableId);
        return result;
    }

    @Override
    public HasDataRequestImpl clone() {
        try {
            return (HasDataRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static HasDataRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements HasDataRequestBuilder {
        private int partitionId;

        private int tableId;

        @Override
        public HasDataRequestBuilder partitionId(int partitionId) {
            this.partitionId = partitionId;
            return this;
        }

        @Override
        public HasDataRequestBuilder tableId(int tableId) {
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
        public HasDataRequest build() {
            return new HasDataRequestImpl(partitionId, tableId);
        }
    }
}
