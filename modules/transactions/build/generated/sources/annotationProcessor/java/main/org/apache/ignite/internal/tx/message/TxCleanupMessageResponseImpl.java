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

public class TxCleanupMessageResponseImpl implements TxCleanupMessageResponse, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 8;

    @IgniteToStringInclude
    private final CleanupReplicatedInfoMessage result;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private TxCleanupMessageResponseImpl(CleanupReplicatedInfoMessage result,
            HybridTimestamp timestamp) {
        this.result = result;
        this.timestamp = timestamp;
    }

    @Override
    public CleanupReplicatedInfoMessage result() {
        return result;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return TxCleanupMessageResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxCleanupMessageResponseImpl.class, this);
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
        var otherMessage = (TxCleanupMessageResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.timestamp, otherMessage.timestamp);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.timestamp);
        return result;
    }

    @Override
    public TxCleanupMessageResponseImpl clone() {
        try {
            return (TxCleanupMessageResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxCleanupMessageResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (result != null) result.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (result != null) result.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements TxCleanupMessageResponseBuilder {
        private CleanupReplicatedInfoMessage result;

        private HybridTimestamp timestamp;

        @Override
        public TxCleanupMessageResponseBuilder result(CleanupReplicatedInfoMessage result) {
            this.result = result;
            return this;
        }

        @Override
        public TxCleanupMessageResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public CleanupReplicatedInfoMessage result() {
            return result;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TxCleanupMessageResponse build() {
            return new TxCleanupMessageResponseImpl(result, timestamp);
        }
    }
}
