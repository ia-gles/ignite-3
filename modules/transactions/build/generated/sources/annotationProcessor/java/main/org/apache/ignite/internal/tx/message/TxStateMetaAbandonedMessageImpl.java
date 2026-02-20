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

public class TxStateMetaAbandonedMessageImpl implements TxStateMetaAbandonedMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 16;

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
    private final long lastAbandonedMarkerTs;

    @IgniteToStringInclude
    private final UUID txCoordinatorId;

    @IgniteToStringInclude
    private final TxState txState;

    private TxStateMetaAbandonedMessageImpl(Long cleanupCompletionTimestamp,
            ReplicationGroupIdMessage commitPartitionId, HybridTimestamp commitTimestamp,
            Long initialVacuumObservationTimestamp, Boolean isFinishedDueToTimeout,
            long lastAbandonedMarkerTs, UUID txCoordinatorId, TxState txState) {
        this.cleanupCompletionTimestamp = cleanupCompletionTimestamp;
        this.commitPartitionId = commitPartitionId;
        this.commitTimestamp = commitTimestamp;
        this.initialVacuumObservationTimestamp = initialVacuumObservationTimestamp;
        this.isFinishedDueToTimeout = isFinishedDueToTimeout;
        this.lastAbandonedMarkerTs = lastAbandonedMarkerTs;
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
    public long lastAbandonedMarkerTs() {
        return lastAbandonedMarkerTs;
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
        return TxStateMetaAbandonedMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxStateMetaAbandonedMessageImpl.class, this);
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
        var otherMessage = (TxStateMetaAbandonedMessageImpl)other;
        return Objects.equals(this.cleanupCompletionTimestamp, otherMessage.cleanupCompletionTimestamp) && Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.initialVacuumObservationTimestamp, otherMessage.initialVacuumObservationTimestamp) && Objects.equals(this.isFinishedDueToTimeout, otherMessage.isFinishedDueToTimeout) && Objects.equals(this.txCoordinatorId, otherMessage.txCoordinatorId) && Objects.equals(this.txState, otherMessage.txState) && this.lastAbandonedMarkerTs == otherMessage.lastAbandonedMarkerTs;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.lastAbandonedMarkerTs, this.cleanupCompletionTimestamp, this.commitPartitionId, this.commitTimestamp, this.initialVacuumObservationTimestamp, this.isFinishedDueToTimeout, this.txCoordinatorId, this.txState);
        return result;
    }

    @Override
    public TxStateMetaAbandonedMessageImpl clone() {
        try {
            return (TxStateMetaAbandonedMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxStateMetaAbandonedMessageBuilder builder() {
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

    private static class Builder implements TxStateMetaAbandonedMessageBuilder {
        private Long cleanupCompletionTimestamp;

        private ReplicationGroupIdMessage commitPartitionId;

        private HybridTimestamp commitTimestamp;

        private Long initialVacuumObservationTimestamp;

        private Boolean isFinishedDueToTimeout;

        private long lastAbandonedMarkerTs;

        private UUID txCoordinatorId;

        private TxState txState;

        @Override
        public TxStateMetaAbandonedMessageBuilder cleanupCompletionTimestamp(
                Long cleanupCompletionTimestamp) {
            this.cleanupCompletionTimestamp = cleanupCompletionTimestamp;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder commitTimestamp(HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder initialVacuumObservationTimestamp(
                Long initialVacuumObservationTimestamp) {
            this.initialVacuumObservationTimestamp = initialVacuumObservationTimestamp;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder isFinishedDueToTimeout(
                Boolean isFinishedDueToTimeout) {
            this.isFinishedDueToTimeout = isFinishedDueToTimeout;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder lastAbandonedMarkerTs(
                long lastAbandonedMarkerTs) {
            this.lastAbandonedMarkerTs = lastAbandonedMarkerTs;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder txCoordinatorId(UUID txCoordinatorId) {
            this.txCoordinatorId = txCoordinatorId;
            return this;
        }

        @Override
        public TxStateMetaAbandonedMessageBuilder txState(TxState txState) {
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
        public long lastAbandonedMarkerTs() {
            return lastAbandonedMarkerTs;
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
        public TxStateMetaAbandonedMessage build() {
            return new TxStateMetaAbandonedMessageImpl(cleanupCompletionTimestamp, commitPartitionId, commitTimestamp, initialVacuumObservationTimestamp, isFinishedDueToTimeout, lastAbandonedMarkerTs, txCoordinatorId, Objects.requireNonNull(txState, "txState is not marked @Nullable"));
        }
    }
}
