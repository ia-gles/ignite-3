package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Boolean;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tx.TxState;

public class TxStateMetaFinishingMessageImpl implements TxStateMetaFinishingMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 17;

    @IgniteToStringInclude
    private final Long cleanupCompletionTimestamp;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage commitPartitionId;

    @IgniteToStringInclude
    private final HybridTimestamp commitTimestamp;

    @IgniteToStringInclude
    private final Long initialVacuumObservationTimestamp;

    @IgniteToStringInclude
    private final Boolean isFinishedDueToTimeout;

    @IgniteToStringInclude
    private final UUID txCoordinatorId;

    @IgniteToStringInclude
    private final TxState txState;

    private TxStateMetaFinishingMessageImpl(Long cleanupCompletionTimestamp,
            ReplicationGroupIdMessage commitPartitionId, HybridTimestamp commitTimestamp,
            Long initialVacuumObservationTimestamp, Boolean isFinishedDueToTimeout,
            UUID txCoordinatorId, TxState txState) {
        this.cleanupCompletionTimestamp = cleanupCompletionTimestamp;
        this.commitPartitionId = commitPartitionId;
        this.commitTimestamp = commitTimestamp;
        this.initialVacuumObservationTimestamp = initialVacuumObservationTimestamp;
        this.isFinishedDueToTimeout = isFinishedDueToTimeout;
        this.txCoordinatorId = txCoordinatorId;
        this.txState = txState;
    }

    @Override
    public Long cleanupCompletionTimestamp() {
        return cleanupCompletionTimestamp;
    }

    @Override
    public ReplicationGroupIdMessage commitPartitionId() {
        return commitPartitionId;
    }

    @Override
    public HybridTimestamp commitTimestamp() {
        return commitTimestamp;
    }

    @Override
    public Long initialVacuumObservationTimestamp() {
        return initialVacuumObservationTimestamp;
    }

    @Override
    public Boolean isFinishedDueToTimeout() {
        return isFinishedDueToTimeout;
    }

    @Override
    public UUID txCoordinatorId() {
        return txCoordinatorId;
    }

    @Override
    public TxState txState() {
        return txState;
    }

    @Override
    public MessageSerializer serializer() {
        return TxStateMetaFinishingMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxStateMetaFinishingMessageImpl.class, this);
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
        var otherMessage = (TxStateMetaFinishingMessageImpl)other;
        return Objects.equals(this.cleanupCompletionTimestamp, otherMessage.cleanupCompletionTimestamp) && Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.initialVacuumObservationTimestamp, otherMessage.initialVacuumObservationTimestamp) && Objects.equals(this.isFinishedDueToTimeout, otherMessage.isFinishedDueToTimeout) && Objects.equals(this.txCoordinatorId, otherMessage.txCoordinatorId) && Objects.equals(this.txState, otherMessage.txState);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.cleanupCompletionTimestamp, this.commitPartitionId, this.commitTimestamp, this.initialVacuumObservationTimestamp, this.isFinishedDueToTimeout, this.txCoordinatorId, this.txState);
        return result;
    }

    @Override
    public TxStateMetaFinishingMessageImpl clone() {
        try {
            return (TxStateMetaFinishingMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxStateMetaFinishingMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements TxStateMetaFinishingMessageBuilder {
        private Long cleanupCompletionTimestamp;

        private ReplicationGroupIdMessage commitPartitionId;

        private HybridTimestamp commitTimestamp;

        private Long initialVacuumObservationTimestamp;

        private Boolean isFinishedDueToTimeout;

        private UUID txCoordinatorId;

        private TxState txState;

        @Override
        public TxStateMetaFinishingMessageBuilder cleanupCompletionTimestamp(
                Long cleanupCompletionTimestamp) {
            this.cleanupCompletionTimestamp = cleanupCompletionTimestamp;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder commitTimestamp(HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder initialVacuumObservationTimestamp(
                Long initialVacuumObservationTimestamp) {
            this.initialVacuumObservationTimestamp = initialVacuumObservationTimestamp;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder isFinishedDueToTimeout(
                Boolean isFinishedDueToTimeout) {
            this.isFinishedDueToTimeout = isFinishedDueToTimeout;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder txCoordinatorId(UUID txCoordinatorId) {
            this.txCoordinatorId = txCoordinatorId;
            return this;
        }

        @Override
        public TxStateMetaFinishingMessageBuilder txState(TxState txState) {
            Objects.requireNonNull(txState, "txState is not marked @Nullable");
            this.txState = txState;
            return this;
        }

        @Override
        public Long cleanupCompletionTimestamp() {
            return cleanupCompletionTimestamp;
        }

        @Override
        public ReplicationGroupIdMessage commitPartitionId() {
            return commitPartitionId;
        }

        @Override
        public HybridTimestamp commitTimestamp() {
            return commitTimestamp;
        }

        @Override
        public Long initialVacuumObservationTimestamp() {
            return initialVacuumObservationTimestamp;
        }

        @Override
        public Boolean isFinishedDueToTimeout() {
            return isFinishedDueToTimeout;
        }

        @Override
        public UUID txCoordinatorId() {
            return txCoordinatorId;
        }

        @Override
        public TxState txState() {
            return txState;
        }

        @Override
        public TxStateMetaFinishingMessage build() {
            return new TxStateMetaFinishingMessageImpl(cleanupCompletionTimestamp, commitPartitionId, commitTimestamp, initialVacuumObservationTimestamp, isFinishedDueToTimeout, txCoordinatorId, Objects.requireNonNull(txState, "txState is not marked @Nullable"));
        }
    }
}
