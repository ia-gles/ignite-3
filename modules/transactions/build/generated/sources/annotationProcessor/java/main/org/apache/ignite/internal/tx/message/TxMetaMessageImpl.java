package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tx.TxState;

public class TxMetaMessageImpl implements TxMetaMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 14;

    @IgniteToStringInclude
    private final HybridTimestamp commitTimestamp;

    @IgniteToStringInclude
    private final List<EnlistedPartitionGroupMessage> enlistedPartitions;

    @IgniteToStringInclude
    private final TxState txState;

    private TxMetaMessageImpl(HybridTimestamp commitTimestamp,
            List<EnlistedPartitionGroupMessage> enlistedPartitions, TxState txState) {
        this.commitTimestamp = commitTimestamp;
        this.enlistedPartitions = enlistedPartitions;
        this.txState = txState;
    }

    @Override
    public HybridTimestamp commitTimestamp() {
        return commitTimestamp;
    }

    @Override
    public List<EnlistedPartitionGroupMessage> enlistedPartitions() {
        return enlistedPartitions;
    }

    @Override
    public TxState txState() {
        return txState;
    }

    @Override
    public MessageSerializer serializer() {
        return TxMetaMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxMetaMessageImpl.class, this);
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
        var otherMessage = (TxMetaMessageImpl)other;
        return Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.enlistedPartitions, otherMessage.enlistedPartitions) && Objects.equals(this.txState, otherMessage.txState);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.commitTimestamp, this.enlistedPartitions, this.txState);
        return result;
    }

    @Override
    public TxMetaMessageImpl clone() {
        try {
            return (TxMetaMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxMetaMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (enlistedPartitions != null) {
            for (EnlistedPartitionGroupMessage obj : enlistedPartitions) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (enlistedPartitions != null) {
            for (EnlistedPartitionGroupMessage obj : enlistedPartitions) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements TxMetaMessageBuilder {
        private HybridTimestamp commitTimestamp;

        private List<EnlistedPartitionGroupMessage> enlistedPartitions;

        private TxState txState;

        @Override
        public TxMetaMessageBuilder commitTimestamp(HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public TxMetaMessageBuilder enlistedPartitions(
                List<EnlistedPartitionGroupMessage> enlistedPartitions) {
            Objects.requireNonNull(enlistedPartitions, "enlistedPartitions is not marked @Nullable");
            this.enlistedPartitions = enlistedPartitions;
            return this;
        }

        @Override
        public TxMetaMessageBuilder txState(TxState txState) {
            Objects.requireNonNull(txState, "txState is not marked @Nullable");
            this.txState = txState;
            return this;
        }

        @Override
        public HybridTimestamp commitTimestamp() {
            return commitTimestamp;
        }

        @Override
        public List<EnlistedPartitionGroupMessage> enlistedPartitions() {
            return enlistedPartitions;
        }

        @Override
        public TxState txState() {
            return txState;
        }

        @Override
        public TxMetaMessage build() {
            return new TxMetaMessageImpl(commitTimestamp, Objects.requireNonNull(enlistedPartitions, "enlistedPartitions is not marked @Nullable"), Objects.requireNonNull(txState, "txState is not marked @Nullable"));
        }
    }
}
