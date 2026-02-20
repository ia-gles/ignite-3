package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteStringifier;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tostring.SizeOnlyStringifier;

public class ReadWriteMultiRowPkReplicaRequestImpl implements ReadWriteMultiRowPkReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 20;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage commitPartitionId;

    @IgniteToStringInclude
    private final UUID coordinatorId;

    @IgniteToStringInclude
    private final BiConsumer<Object, Throwable> delayedAckProcessor;

    @IgniteToStringInclude
    private final Long enlistmentConsistencyToken;

    @IgniteToStringInclude
    private final boolean full;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteStringifier(
            name = "primaryKeys.size",
            value = SizeOnlyStringifier.class
    )
    private final List<ByteBuffer> primaryKeys;

    @IgniteToStringInclude
    private final RequestType requestType;

    @IgniteToStringInclude
    private final int schemaVersion;

    @IgniteToStringInclude
    private final boolean skipDelayedAck;

    @IgniteToStringInclude
    private final int tableId;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID transactionId;

    private ReadWriteMultiRowPkReplicaRequestImpl(ReplicationGroupIdMessage commitPartitionId,
            UUID coordinatorId, BiConsumer<Object, Throwable> delayedAckProcessor,
            Long enlistmentConsistencyToken, boolean full, ReplicationGroupIdMessage groupId,
            List<ByteBuffer> primaryKeys, RequestType requestType, int schemaVersion,
            boolean skipDelayedAck, int tableId, HybridTimestamp timestamp, UUID transactionId) {
        this.commitPartitionId = commitPartitionId;
        this.coordinatorId = coordinatorId;
        this.delayedAckProcessor = delayedAckProcessor;
        this.enlistmentConsistencyToken = enlistmentConsistencyToken;
        this.full = full;
        this.groupId = groupId;
        this.primaryKeys = primaryKeys;
        this.requestType = requestType;
        this.schemaVersion = schemaVersion;
        this.skipDelayedAck = skipDelayedAck;
        this.tableId = tableId;
        this.timestamp = timestamp;
        this.transactionId = transactionId;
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
    public boolean full() {
        return full;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public List<ByteBuffer> primaryKeys() {
        return primaryKeys;
    }

    @Override
    public RequestType requestType() {
        return requestType;
    }

    @Override
    public int schemaVersion() {
        return schemaVersion;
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
    public MessageSerializer serializer() {
        return ReadWriteMultiRowPkReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadWriteMultiRowPkReplicaRequestImpl.class, this);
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
        var otherMessage = (ReadWriteMultiRowPkReplicaRequestImpl)other;
        return Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.coordinatorId, otherMessage.coordinatorId) && Objects.equals(this.delayedAckProcessor, otherMessage.delayedAckProcessor) && Objects.equals(this.enlistmentConsistencyToken, otherMessage.enlistmentConsistencyToken) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.primaryKeys, otherMessage.primaryKeys) && Objects.equals(this.requestType, otherMessage.requestType) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.transactionId, otherMessage.transactionId) && this.full == otherMessage.full && this.schemaVersion == otherMessage.schemaVersion && this.skipDelayedAck == otherMessage.skipDelayedAck && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.full, this.schemaVersion, this.skipDelayedAck, this.tableId, this.commitPartitionId, this.coordinatorId, this.delayedAckProcessor, this.enlistmentConsistencyToken, this.groupId, this.primaryKeys, this.requestType, this.timestamp, this.transactionId);
        return result;
    }

    @Override
    public ReadWriteMultiRowPkReplicaRequestImpl clone() {
        try {
            return (ReadWriteMultiRowPkReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadWriteMultiRowPkReplicaRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.prepareMarshal(usedDescriptors, marshaller);
        if (groupId != null) groupId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.unmarshal(marshaller, descriptorsObj);
        if (groupId != null) groupId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements ReadWriteMultiRowPkReplicaRequestBuilder {
        private ReplicationGroupIdMessage commitPartitionId;

        private UUID coordinatorId;

        private BiConsumer<Object, Throwable> delayedAckProcessor;

        private Long enlistmentConsistencyToken;

        private boolean full;

        private ReplicationGroupIdMessage groupId;

        private List<ByteBuffer> primaryKeys;

        private RequestType requestType;

        private int schemaVersion;

        private boolean skipDelayedAck;

        private int tableId;

        private HybridTimestamp timestamp;

        private UUID transactionId;

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable");
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder coordinatorId(UUID coordinatorId) {
            Objects.requireNonNull(coordinatorId, "coordinatorId is not marked @Nullable");
            this.coordinatorId = coordinatorId;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder delayedAckProcessor(
                BiConsumer<Object, Throwable> delayedAckProcessor) {
            this.delayedAckProcessor = delayedAckProcessor;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder enlistmentConsistencyToken(
                Long enlistmentConsistencyToken) {
            Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable");
            this.enlistmentConsistencyToken = enlistmentConsistencyToken;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder full(boolean full) {
            this.full = full;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder primaryKeys(List<ByteBuffer> primaryKeys) {
            Objects.requireNonNull(primaryKeys, "primaryKeys is not marked @Nullable");
            this.primaryKeys = primaryKeys;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder requestType(RequestType requestType) {
            Objects.requireNonNull(requestType, "requestType is not marked @Nullable");
            this.requestType = requestType;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder schemaVersion(int schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck) {
            this.skipDelayedAck = skipDelayedAck;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public ReadWriteMultiRowPkReplicaRequestBuilder transactionId(UUID transactionId) {
            Objects.requireNonNull(transactionId, "transactionId is not marked @Nullable");
            this.transactionId = transactionId;
            return this;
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
        public boolean full() {
            return full;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public List<ByteBuffer> primaryKeys() {
            return primaryKeys;
        }

        @Override
        public RequestType requestType() {
            return requestType;
        }

        @Override
        public int schemaVersion() {
            return schemaVersion;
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
        public ReadWriteMultiRowPkReplicaRequest build() {
            return new ReadWriteMultiRowPkReplicaRequestImpl(Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable"), Objects.requireNonNull(coordinatorId, "coordinatorId is not marked @Nullable"), delayedAckProcessor, Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable"), full, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(primaryKeys, "primaryKeys is not marked @Nullable"), Objects.requireNonNull(requestType, "requestType is not marked @Nullable"), schemaVersion, skipDelayedAck, tableId, timestamp, Objects.requireNonNull(transactionId, "transactionId is not marked @Nullable"));
        }
    }
}
