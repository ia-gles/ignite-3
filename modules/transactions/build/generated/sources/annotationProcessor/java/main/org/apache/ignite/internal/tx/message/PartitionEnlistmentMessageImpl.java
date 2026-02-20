package org.apache.ignite.internal.tx.message;

import java.lang.Cloneable;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class PartitionEnlistmentMessageImpl implements PartitionEnlistmentMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 19;

    @IgniteToStringInclude
    private final String primaryConsistentId;

    @IgniteToStringInclude
    private final Set<Integer> tableIds;

    private PartitionEnlistmentMessageImpl(String primaryConsistentId, Set<Integer> tableIds) {
        this.primaryConsistentId = primaryConsistentId;
        this.tableIds = tableIds;
    }

    @Override
    public String primaryConsistentId() {
        return primaryConsistentId;
    }

    @Override
    public Set<Integer> tableIds() {
        return tableIds;
    }

    @Override
    public MessageSerializer serializer() {
        return PartitionEnlistmentMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(PartitionEnlistmentMessageImpl.class, this);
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
        var otherMessage = (PartitionEnlistmentMessageImpl)other;
        return Objects.equals(this.primaryConsistentId, otherMessage.primaryConsistentId) && Objects.equals(this.tableIds, otherMessage.tableIds);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.primaryConsistentId, this.tableIds);
        return result;
    }

    @Override
    public PartitionEnlistmentMessageImpl clone() {
        try {
            return (PartitionEnlistmentMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static PartitionEnlistmentMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements PartitionEnlistmentMessageBuilder {
        private String primaryConsistentId;

        private Set<Integer> tableIds;

        @Override
        public PartitionEnlistmentMessageBuilder primaryConsistentId(String primaryConsistentId) {
            Objects.requireNonNull(primaryConsistentId, "primaryConsistentId is not marked @Nullable");
            this.primaryConsistentId = primaryConsistentId;
            return this;
        }

        @Override
        public PartitionEnlistmentMessageBuilder tableIds(Set<Integer> tableIds) {
            Objects.requireNonNull(tableIds, "tableIds is not marked @Nullable");
            this.tableIds = tableIds;
            return this;
        }

        @Override
        public String primaryConsistentId() {
            return primaryConsistentId;
        }

        @Override
        public Set<Integer> tableIds() {
            return tableIds;
        }

        @Override
        public PartitionEnlistmentMessage build() {
            return new PartitionEnlistmentMessageImpl(Objects.requireNonNull(primaryConsistentId, "primaryConsistentId is not marked @Nullable"), Objects.requireNonNull(tableIds, "tableIds is not marked @Nullable"));
        }
    }
}
