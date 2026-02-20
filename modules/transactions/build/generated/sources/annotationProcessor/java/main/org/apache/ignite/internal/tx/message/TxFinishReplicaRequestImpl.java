package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TxFinishReplicaRequestImpl implements TxFinishReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final boolean commit;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage commitPartitionId;

    @IgniteToStringInclude
    private final HybridTimestamp commitTimestamp;

    @IgniteToStringInclude
    private final Long enlistmentConsistencyToken;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID txId;

    private TxFinishReplicaRequestImpl(boolean commit, ReplicationGroupIdMessage commitPartitionId,
            HybridTimestamp commitTimestamp, Long enlistmentConsistencyToken,
            ReplicationGroupIdMessage groupId,
            Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups,
            HybridTimestamp timestamp, UUID txId) {
        this.commit = commit;
        this.commitPartitionId = commitPartitionId;
        this.commitTimestamp = commitTimestamp;
        this.enlistmentConsistencyToken = enlistmentConsistencyToken;
        this.groupId = groupId;
        this.groups = groups;
        this.timestamp = timestamp;
        this.txId = txId;
    }

    @Override
    public boolean commit() {
        return commit;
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
    public Long enlistmentConsistencyToken() {
        return enlistmentConsistencyToken;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups() {
        return groups;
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
        return TxFinishReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxFinishReplicaRequestImpl.class, this);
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
        var otherMessage = (TxFinishReplicaRequestImpl)other;
        return Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.enlistmentConsistencyToken, otherMessage.enlistmentConsistencyToken) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.groups, otherMessage.groups) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.txId, otherMessage.txId) && this.commit == otherMessage.commit;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.commit, this.commitPartitionId, this.commitTimestamp, this.enlistmentConsistencyToken, this.groupId, this.groups, this.timestamp, this.txId);
        return result;
    }

    @Override
    public TxFinishReplicaRequestImpl clone() {
        try {
            return (TxFinishReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxFinishReplicaRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.prepareMarshal(usedDescriptors, marshaller);
        if (groupId != null) groupId.prepareMarshal(usedDescriptors, marshaller);
        if (groups != null) {
            Set<Map.Entry<ReplicationGroupIdMessage, PartitionEnlistmentMessage>> groupsEntrySet = groups.entrySet();
            for (Map.Entry<ReplicationGroupIdMessage, PartitionEnlistmentMessage> entry : groupsEntrySet) {
                ReplicationGroupIdMessage key = entry.getKey();
                PartitionEnlistmentMessage value = entry.getValue();
                if (key != null) key.prepareMarshal(usedDescriptors, marshaller);
                if (value != null) value.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (commitPartitionId != null) commitPartitionId.unmarshal(marshaller, descriptorsObj);
        if (groupId != null) groupId.unmarshal(marshaller, descriptorsObj);
        if (groups != null) {
            Set<Map.Entry<ReplicationGroupIdMessage, PartitionEnlistmentMessage>> groupsEntrySet = groups.entrySet();
            for (Map.Entry<ReplicationGroupIdMessage, PartitionEnlistmentMessage> entry : groupsEntrySet) {
                ReplicationGroupIdMessage key = entry.getKey();
                PartitionEnlistmentMessage value = entry.getValue();
                if (key != null) key.unmarshal(marshaller, descriptorsObj);
                if (value != null) value.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements TxFinishReplicaRequestBuilder {
        private boolean commit;

        private ReplicationGroupIdMessage commitPartitionId;

        private HybridTimestamp commitTimestamp;

        private Long enlistmentConsistencyToken;

        private ReplicationGroupIdMessage groupId;

        private Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups;

        private HybridTimestamp timestamp;

        private UUID txId;

        @Override
        public TxFinishReplicaRequestBuilder commit(boolean commit) {
            this.commit = commit;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable");
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder commitTimestamp(HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder enlistmentConsistencyToken(
                Long enlistmentConsistencyToken) {
            Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable");
            this.enlistmentConsistencyToken = enlistmentConsistencyToken;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder groups(
                Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups) {
            Objects.requireNonNull(groups, "groups is not marked @Nullable");
            this.groups = groups;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public TxFinishReplicaRequestBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public boolean commit() {
            return commit;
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
        public Long enlistmentConsistencyToken() {
            return enlistmentConsistencyToken;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups() {
            return groups;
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
        public TxFinishReplicaRequest build() {
            return new TxFinishReplicaRequestImpl(commit, Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable"), commitTimestamp, Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable"), Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(groups, "groups is not marked @Nullable"), timestamp, Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
