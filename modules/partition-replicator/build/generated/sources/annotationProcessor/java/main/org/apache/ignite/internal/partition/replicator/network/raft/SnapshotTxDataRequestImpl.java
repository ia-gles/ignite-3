package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SnapshotTxDataRequestImpl implements SnapshotTxDataRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 15;

    @IgniteToStringInclude
    private final UUID id;

    @IgniteToStringInclude
    private final int maxTransactionsInBatch;

    private SnapshotTxDataRequestImpl(UUID id, int maxTransactionsInBatch) {
        this.id = id;
        this.maxTransactionsInBatch = maxTransactionsInBatch;
    }

    @Override
    public UUID id() {
        return id;
    }

    @Override
    public int maxTransactionsInBatch() {
        return maxTransactionsInBatch;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotTxDataRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotTxDataRequestImpl.class, this);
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
        var otherMessage = (SnapshotTxDataRequestImpl)other;
        return Objects.equals(this.id, otherMessage.id) && this.maxTransactionsInBatch == otherMessage.maxTransactionsInBatch;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.maxTransactionsInBatch, this.id);
        return result;
    }

    @Override
    public SnapshotTxDataRequestImpl clone() {
        try {
            return (SnapshotTxDataRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotTxDataRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SnapshotTxDataRequestBuilder {
        private UUID id;

        private int maxTransactionsInBatch;

        @Override
        public SnapshotTxDataRequestBuilder id(UUID id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public SnapshotTxDataRequestBuilder maxTransactionsInBatch(int maxTransactionsInBatch) {
            this.maxTransactionsInBatch = maxTransactionsInBatch;
            return this;
        }

        @Override
        public UUID id() {
            return id;
        }

        @Override
        public int maxTransactionsInBatch() {
            return maxTransactionsInBatch;
        }

        @Override
        public SnapshotTxDataRequest build() {
            return new SnapshotTxDataRequestImpl(Objects.requireNonNull(id, "id is not marked @Nullable"), maxTransactionsInBatch);
        }
    }
}
