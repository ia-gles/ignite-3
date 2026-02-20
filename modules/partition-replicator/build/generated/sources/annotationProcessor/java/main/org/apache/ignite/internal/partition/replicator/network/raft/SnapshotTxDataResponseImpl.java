package org.apache.ignite.internal.partition.replicator.network.raft;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tx.message.TxMetaMessage;

public class SnapshotTxDataResponseImpl implements SnapshotTxDataResponse, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 16;

    @IgniteToStringInclude
    private final boolean finish;

    @IgniteToStringInclude
    private final List<UUID> txIds;

    @IgniteToStringInclude
    private final List<TxMetaMessage> txMeta;

    private SnapshotTxDataResponseImpl(boolean finish, List<UUID> txIds,
            List<TxMetaMessage> txMeta) {
        this.finish = finish;
        this.txIds = txIds;
        this.txMeta = txMeta;
    }

    @Override
    public boolean finish() {
        return finish;
    }

    @Override
    public List<UUID> txIds() {
        return txIds;
    }

    @Override
    public List<TxMetaMessage> txMeta() {
        return txMeta;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotTxDataResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotTxDataResponseImpl.class, this);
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
        var otherMessage = (SnapshotTxDataResponseImpl)other;
        return Objects.equals(this.txIds, otherMessage.txIds) && Objects.equals(this.txMeta, otherMessage.txMeta) && this.finish == otherMessage.finish;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.finish, this.txIds, this.txMeta);
        return result;
    }

    @Override
    public SnapshotTxDataResponseImpl clone() {
        try {
            return (SnapshotTxDataResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotTxDataResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (txMeta != null) {
            for (TxMetaMessage obj : txMeta) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (txMeta != null) {
            for (TxMetaMessage obj : txMeta) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements SnapshotTxDataResponseBuilder {
        private boolean finish;

        private List<UUID> txIds;

        private List<TxMetaMessage> txMeta;

        @Override
        public SnapshotTxDataResponseBuilder finish(boolean finish) {
            this.finish = finish;
            return this;
        }

        @Override
        public SnapshotTxDataResponseBuilder txIds(List<UUID> txIds) {
            Objects.requireNonNull(txIds, "txIds is not marked @Nullable");
            this.txIds = txIds;
            return this;
        }

        @Override
        public SnapshotTxDataResponseBuilder txMeta(List<TxMetaMessage> txMeta) {
            Objects.requireNonNull(txMeta, "txMeta is not marked @Nullable");
            this.txMeta = txMeta;
            return this;
        }

        @Override
        public boolean finish() {
            return finish;
        }

        @Override
        public List<UUID> txIds() {
            return txIds;
        }

        @Override
        public List<TxMetaMessage> txMeta() {
            return txMeta;
        }

        @Override
        public SnapshotTxDataResponse build() {
            return new SnapshotTxDataResponseImpl(finish, Objects.requireNonNull(txIds, "txIds is not marked @Nullable"), Objects.requireNonNull(txMeta, "txMeta is not marked @Nullable"));
        }
    }
}
