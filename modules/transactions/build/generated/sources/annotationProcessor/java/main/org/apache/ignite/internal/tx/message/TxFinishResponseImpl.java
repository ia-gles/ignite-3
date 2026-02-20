package org.apache.ignite.internal.tx.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TxFinishResponseImpl implements TxFinishResponse, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final String errorMessage;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private TxFinishResponseImpl(String errorMessage, HybridTimestamp timestamp) {
        this.errorMessage = errorMessage;
        this.timestamp = timestamp;
    }

    @Override
    public String errorMessage() {
        return errorMessage;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return TxFinishResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxFinishResponseImpl.class, this);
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
        var otherMessage = (TxFinishResponseImpl)other;
        return Objects.equals(this.errorMessage, otherMessage.errorMessage) && Objects.equals(this.timestamp, otherMessage.timestamp);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.errorMessage, this.timestamp);
        return result;
    }

    @Override
    public TxFinishResponseImpl clone() {
        try {
            return (TxFinishResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxFinishResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements TxFinishResponseBuilder {
        private String errorMessage;

        private HybridTimestamp timestamp;

        @Override
        public TxFinishResponseBuilder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        @Override
        public TxFinishResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public String errorMessage() {
            return errorMessage;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TxFinishResponse build() {
            return new TxFinishResponseImpl(errorMessage, timestamp);
        }
    }
}
