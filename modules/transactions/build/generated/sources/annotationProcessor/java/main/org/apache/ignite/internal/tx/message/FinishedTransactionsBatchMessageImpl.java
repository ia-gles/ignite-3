package org.apache.ignite.internal.tx.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class FinishedTransactionsBatchMessageImpl implements FinishedTransactionsBatchMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final Collection<UUID> transactions;

    private FinishedTransactionsBatchMessageImpl(HybridTimestamp timestamp,
            Collection<UUID> transactions) {
        this.timestamp = timestamp;
        this.transactions = transactions;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public Collection<UUID> transactions() {
        return transactions;
    }

    @Override
    public MessageSerializer serializer() {
        return FinishedTransactionsBatchMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(FinishedTransactionsBatchMessageImpl.class, this);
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
        var otherMessage = (FinishedTransactionsBatchMessageImpl)other;
        return Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.transactions, otherMessage.transactions);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.timestamp, this.transactions);
        return result;
    }

    @Override
    public FinishedTransactionsBatchMessageImpl clone() {
        try {
            return (FinishedTransactionsBatchMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static FinishedTransactionsBatchMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements FinishedTransactionsBatchMessageBuilder {
        private HybridTimestamp timestamp;

        private Collection<UUID> transactions;

        @Override
        public FinishedTransactionsBatchMessageBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public FinishedTransactionsBatchMessageBuilder transactions(Collection<UUID> transactions) {
            Objects.requireNonNull(transactions, "transactions is not marked @Nullable");
            this.transactions = transactions;
            return this;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public Collection<UUID> transactions() {
            return transactions;
        }

        @Override
        public FinishedTransactionsBatchMessage build() {
            return new FinishedTransactionsBatchMessageImpl(timestamp, Objects.requireNonNull(transactions, "transactions is not marked @Nullable"));
        }
    }
}
