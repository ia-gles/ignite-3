package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TxCleanupMessageErrorResponseImpl implements TxCleanupMessageErrorResponse, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 9;

    @IgniteToStringInclude
    private final CleanupReplicatedInfoMessage result;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID txId;

    private TxCleanupMessageErrorResponseImpl(CleanupReplicatedInfoMessage result,
            Throwable throwable, byte[] throwableByteArray, HybridTimestamp timestamp, UUID txId) {
        this.result = result;
        if (throwable == null && throwableByteArray == null) {
            throw new NullPointerException("throwable is not marked @Nullable");
        }
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
        this.timestamp = timestamp;
        this.txId = txId;
    }

    @Override
    public CleanupReplicatedInfoMessage result() {
        return result;
    }

    byte[] throwableByteArray() {
        return throwableByteArray;
    }

    @Override
    public Throwable throwable() {
        return throwable;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return TxCleanupMessageErrorResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxCleanupMessageErrorResponseImpl.class, this);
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
        var otherMessage = (TxCleanupMessageErrorResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result) && Objects.equals(this.throwable, otherMessage.throwable) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.txId, otherMessage.txId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result, this.throwable, this.timestamp, this.txId);
        return result;
    }

    @Override
    public TxCleanupMessageErrorResponseImpl clone() {
        try {
            return (TxCleanupMessageErrorResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxCleanupMessageErrorResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (result != null) result.prepareMarshal(usedDescriptors, marshaller);
        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (result != null) result.unmarshal(marshaller, descriptorsObj);
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements TxCleanupMessageErrorResponseBuilder {
        private CleanupReplicatedInfoMessage result;

        private Throwable throwable;

        private byte[] throwableByteArray;

        private HybridTimestamp timestamp;

        private UUID txId;

        @Override
        public TxCleanupMessageErrorResponseBuilder result(CleanupReplicatedInfoMessage result) {
            this.result = result;
            return this;
        }

        @Override
        public TxCleanupMessageErrorResponseBuilder throwable(Throwable throwable) {
            Objects.requireNonNull(throwable, "throwable is not marked @Nullable");
            this.throwable = throwable;
            return this;
        }

        @Override
        public TxCleanupMessageErrorResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public TxCleanupMessageErrorResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public TxCleanupMessageErrorResponseBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public CleanupReplicatedInfoMessage result() {
            return result;
        }

        @Override
        public Throwable throwable() {
            return throwable;
        }

        @Override
        public byte[] throwableByteArray() {
            return throwableByteArray;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public UUID txId() {
            return txId;
        }

        @Override
        public TxCleanupMessageErrorResponse build() {
            return new TxCleanupMessageErrorResponseImpl(result, throwable, throwableByteArray, timestamp, Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
