package org.apache.ignite.internal.tx.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TxStateCoordinatorRequestImpl implements TxStateCoordinatorRequest, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private final HybridTimestamp readTimestamp;

    @IgniteToStringInclude
    private final UUID txId;

    private TxStateCoordinatorRequestImpl(HybridTimestamp readTimestamp, UUID txId) {
        this.readTimestamp = readTimestamp;
        this.txId = txId;
    }

    @Override
    public HybridTimestamp readTimestamp() {
        return readTimestamp;
    }

    @Override
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return TxStateCoordinatorRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxStateCoordinatorRequestImpl.class, this);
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
        var otherMessage = (TxStateCoordinatorRequestImpl)other;
        return Objects.equals(this.readTimestamp, otherMessage.readTimestamp) && Objects.equals(this.txId, otherMessage.txId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.readTimestamp, this.txId);
        return result;
    }

    @Override
    public TxStateCoordinatorRequestImpl clone() {
        try {
            return (TxStateCoordinatorRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxStateCoordinatorRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TxStateCoordinatorRequestBuilder {
        private HybridTimestamp readTimestamp;

        private UUID txId;

        @Override
        public TxStateCoordinatorRequestBuilder readTimestamp(HybridTimestamp readTimestamp) {
            Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable");
            this.readTimestamp = readTimestamp;
            return this;
        }

        @Override
        public TxStateCoordinatorRequestBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public HybridTimestamp readTimestamp() {
            return readTimestamp;
        }

        @Override
        public UUID txId() {
            return txId;
        }

        @Override
        public TxStateCoordinatorRequest build() {
            return new TxStateCoordinatorRequestImpl(Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable"), Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
