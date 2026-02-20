package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.BitSet;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ReadWriteScanRetrieveBatchReplicaRequestImpl implements ReadWriteScanRetrieveBatchReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private final int batchSize;

    @IgniteToStringInclude
    private final BitSet columnsToInclude;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage commitPartitionId;

    @IgniteToStringInclude
    private final UUID coordinatorId;

    @IgniteToStringInclude
    private final BiConsumer<Object, Throwable> delayedAckProcessor;

    @IgniteToStringInclude
    private final Long enlistmentConsistencyToken;

    @IgniteToStringInclude
    private final BinaryTupleMessage exactKey;

    @IgniteToStringInclude
    private final int flags;

    @IgniteToStringInclude
    private final boolean full;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final Integer indexToUse;

    @IgniteToStringInclude
    private final BinaryTupleMessage lowerBoundPrefix;

    @IgniteToStringInclude
    private final long scanId;

    @IgniteToStringInclude
    private final boolean skipDelayedAck;

    @IgniteToStringInclude
    private final int tableId;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID transactionId;

    @IgniteToStringInclude
    private final BinaryTupleMessage upperBoundPrefix;

    private ReadWriteScanRetrieveBatchReplicaRequestImpl(int batchSize, BitSet columnsToInclude,
            ReplicationGroupIdMessage commitPartitionId, UUID coordinatorId,
            BiConsumer<Object, Throwable> delayedAckProcessor, Long enlistmentConsistencyToken,
            BinaryTupleMessage exactKey, int flags, boolean full, ReplicationGroupIdMessage groupId,
            Integer indexToUse, BinaryTupleMessage lowerBoundPrefix, long scanId,
            boolean skipDelayedAck, int tableId, HybridTimestamp timestamp, UUID transactionId,
            BinaryTupleMessage upperBoundPrefix) {
        this.batchSize = batchSize;
        this.columnsToInclude = columnsToInclude;
        this.commitPartitionId = commitPartitionId;
        this.coordinatorId = coordinatorId;
        this.delayedAckProcessor = delayedAckProcessor;
        this.enlistmentConsistencyToken = enlistmentConsistencyToken;
        this.exactKey = exactKey;
        this.flags = flags;
        this.full = full;
        this.groupId = groupId;
        this.indexToUse = indexToUse;
        this.lowerBoundPrefix = lowerBoundPrefix;
        this.scanId = scanId;
        this.skipDelayedAck = skipDelayedAck;
        this.tableId = tableId;
        this.timestamp = timestamp;
        this.transactionId = transactionId;
        this.upperBoundPrefix = upperBoundPrefix;
    }

    @Override
    public int batchSize() {
        return batchSize;
    }

    @Override
    public BitSet columnsToInclude() {
        return columnsToInclude;
    }

    @Override
    public ReplicationGroupIdMessage commitPartitionId() {
        return commitPartitionId;
    }

    @Override
    public UUID coordinatorId() {
        return coordinatorId;
    }

    @Override
    public BiConsumer<Object, Throwable> delayedAckProcessor() {
        return delayedAckProcessor;
    }

    @Override
    public Long enlistmentConsistencyToken() {
        return enlistmentConsistencyToken;
    }

    @Override
    public BinaryTupleMessage exactKey() {
        return exactKey;
    }

    @Override
    public int flags() {
        return flags;
    }

    @Override
    public boolean full() {
        return full;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public Integer indexToUse() {
        return indexToUse;
    }

    @Override
    public BinaryTupleMessage lowerBoundPrefix() {
        return lowerBoundPrefix;
    }

    @Override
    public long scanId() {
        return scanId;
    }

    @Override
    public boolean skipDelayedAck() {
        return skipDelayedAck;
    }

    @Override
    public int tableId() {
        return tableId;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public UUID transactionId() {
        return transactionId;
    }

    @Override
    public BinaryTupleMessage upperBoundPrefix() {
        return upperBoundPrefix;
    }

    @Override
    public MessageSerializer serializer() {
        return ReadWriteScanRetrieveBatchReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadWriteScanRetrieveBatchReplicaRequestImpl.class, this);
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
        var otherMessage = (ReadWriteScanRetrieveBatchReplicaRequestImpl)other;
        return Objects.equals(this.columnsToInclude, otherMessage.columnsToInclude) && Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.coordinatorId, otherMessage.coordinatorId) && Objects.equals(this.delayedAckProcessor, otherMessage.delayedAckProcessor) && Objects.equals(this.enlistmentConsistencyToken, otherMessage.enlistmentConsistencyToken) && Objects.equals(this.exactKey, otherMessage.exactKey) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.indexToUse, otherMessage.indexToUse) && Objects.equals(this.lowerBoundPrefix, otherMessage.lowerBoundPrefix) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.transactionId, otherMessage.transactionId) && Objects.equals(this.upperBoundPrefix, otherMessage.upperBoundPrefix) && this.batchSize == otherMessage.batchSize && this.flags == otherMessage.flags && this.full == otherMessage.full && this.scanId == otherMessage.scanId && this.skipDelayedAck == otherMessage.skipDelayedAck && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.batchSize, this.flags, this.full, this.scanId, this.skipDelayedAck, this.tableId, this.columnsToInclude, this.commitPartitionId, this.coordinatorId, this.delayedAckProcessor, this.enlistmentConsistencyToken, this.exactKey, this.groupId, this.indexToUse, this.lowerBoundPrefix, this.timestamp, this.transactionId, this.upperBoundPrefix);
        return result;
    }

    @Override
    public ReadWriteScanRetrieveBatchReplicaRequestImpl clone() {
        try {
            return (ReadWriteScanRetrieveBatchReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadWriteScanRetrieveBatchReplicaRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.prepareMarshal(usedDescriptors, marshaller);
        if (exactKey != null) exactKey.prepareMarshal(usedDescriptors, marshaller);
        if (groupId != null) groupId.prepareMarshal(usedDescriptors, marshaller);
        if (lowerBoundPrefix != null) lowerBoundPrefix.prepareMarshal(usedDescriptors, marshaller);
        if (upperBoundPrefix != null) upperBoundPrefix.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.unmarshal(marshaller, descriptorsObj);
        if (exactKey != null) exactKey.unmarshal(marshaller, descriptorsObj);
        if (groupId != null) groupId.unmarshal(marshaller, descriptorsObj);
        if (lowerBoundPrefix != null) lowerBoundPrefix.unmarshal(marshaller, descriptorsObj);
        if (upperBoundPrefix != null) upperBoundPrefix.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements ReadWriteScanRetrieveBatchReplicaRequestBuilder {
        private int batchSize;

        private BitSet columnsToInclude;

        private ReplicationGroupIdMessage commitPartitionId;

        private UUID coordinatorId;

        private BiConsumer<Object, Throwable> delayedAckProcessor;

        private Long enlistmentConsistencyToken;

        private BinaryTupleMessage exactKey;

        private int flags;

        private boolean full;

        private ReplicationGroupIdMessage groupId;

        private Integer indexToUse;

        private BinaryTupleMessage lowerBoundPrefix;

        private long scanId;

        private boolean skipDelayedAck;

        private int tableId;

        private HybridTimestamp timestamp;

        private UUID transactionId;

        private BinaryTupleMessage upperBoundPrefix;

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder batchSize(int batchSize) {
            this.batchSize = batchSize;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder columnsToInclude(
                BitSet columnsToInclude) {
            this.columnsToInclude = columnsToInclude;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable");
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder coordinatorId(UUID coordinatorId) {
            Objects.requireNonNull(coordinatorId, "coordinatorId is not marked @Nullable");
            this.coordinatorId = coordinatorId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder delayedAckProcessor(
                BiConsumer<Object, Throwable> delayedAckProcessor) {
            this.delayedAckProcessor = delayedAckProcessor;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder enlistmentConsistencyToken(
                Long enlistmentConsistencyToken) {
            Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable");
            this.enlistmentConsistencyToken = enlistmentConsistencyToken;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder exactKey(
                BinaryTupleMessage exactKey) {
            this.exactKey = exactKey;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder flags(int flags) {
            this.flags = flags;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder full(boolean full) {
            this.full = full;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder groupId(
                ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder indexToUse(Integer indexToUse) {
            this.indexToUse = indexToUse;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder lowerBoundPrefix(
                BinaryTupleMessage lowerBoundPrefix) {
            this.lowerBoundPrefix = lowerBoundPrefix;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder scanId(long scanId) {
            this.scanId = scanId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder skipDelayedAck(
                boolean skipDelayedAck) {
            this.skipDelayedAck = skipDelayedAck;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder timestamp(
                HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder transactionId(UUID transactionId) {
            Objects.requireNonNull(transactionId, "transactionId is not marked @Nullable");
            this.transactionId = transactionId;
            return this;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequestBuilder upperBoundPrefix(
                BinaryTupleMessage upperBoundPrefix) {
            this.upperBoundPrefix = upperBoundPrefix;
            return this;
        }

        @Override
        public int batchSize() {
            return batchSize;
        }

        @Override
        public BitSet columnsToInclude() {
            return columnsToInclude;
        }

        @Override
        public ReplicationGroupIdMessage commitPartitionId() {
            return commitPartitionId;
        }

        @Override
        public UUID coordinatorId() {
            return coordinatorId;
        }

        @Override
        public BiConsumer<Object, Throwable> delayedAckProcessor() {
            return delayedAckProcessor;
        }

        @Override
        public Long enlistmentConsistencyToken() {
            return enlistmentConsistencyToken;
        }

        @Override
        public BinaryTupleMessage exactKey() {
            return exactKey;
        }

        @Override
        public int flags() {
            return flags;
        }

        @Override
        public boolean full() {
            return full;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public Integer indexToUse() {
            return indexToUse;
        }

        @Override
        public BinaryTupleMessage lowerBoundPrefix() {
            return lowerBoundPrefix;
        }

        @Override
        public long scanId() {
            return scanId;
        }

        @Override
        public boolean skipDelayedAck() {
            return skipDelayedAck;
        }

        @Override
        public int tableId() {
            return tableId;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public UUID transactionId() {
            return transactionId;
        }

        @Override
        public BinaryTupleMessage upperBoundPrefix() {
            return upperBoundPrefix;
        }

        @Override
        public ReadWriteScanRetrieveBatchReplicaRequest build() {
            return new ReadWriteScanRetrieveBatchReplicaRequestImpl(batchSize, columnsToInclude, Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable"), Objects.requireNonNull(coordinatorId, "coordinatorId is not marked @Nullable"), delayedAckProcessor, Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable"), exactKey, flags, full, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), indexToUse, lowerBoundPrefix, scanId, skipDelayedAck, tableId, timestamp, Objects.requireNonNull(transactionId, "transactionId is not marked @Nullable"), upperBoundPrefix);
        }
    }
}
