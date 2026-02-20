package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TxStateResponseImpl implements TxStateResponse, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final TransactionMetaMessage txStateMeta;

    private TxStateResponseImpl(HybridTimestamp timestamp, TransactionMetaMessage txStateMeta) {
        this.timestamp = timestamp;
        this.txStateMeta = txStateMeta;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public TransactionMetaMessage txStateMeta() {
        return txStateMeta;
    }

    @Override
    public MessageSerializer serializer() {
        return TxStateResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxStateResponseImpl.class, this);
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
        var otherMessage = (TxStateResponseImpl)other;
        return Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.txStateMeta, otherMessage.txStateMeta);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.timestamp, this.txStateMeta);
        return result;
    }

    @Override
    public TxStateResponseImpl clone() {
        try {
            return (TxStateResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxStateResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (txStateMeta != null) txStateMeta.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (txStateMeta != null) txStateMeta.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements TxStateResponseBuilder {
        private HybridTimestamp timestamp;

        private TransactionMetaMessage txStateMeta;

        @Override
        public TxStateResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public TxStateResponseBuilder txStateMeta(TransactionMetaMessage txStateMeta) {
            this.txStateMeta = txStateMeta;
            return this;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TransactionMetaMessage txStateMeta() {
            return txStateMeta;
        }

        @Override
        public TxStateResponse build() {
            return new TxStateResponseImpl(timestamp, txStateMeta);
        }
    }
}
