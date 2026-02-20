package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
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

public class TableWriteIntentSwitchReplicaRequestImpl implements TableWriteIntentSwitchReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 21;

    @IgniteToStringInclude
    private final boolean commit;

    @IgniteToStringInclude
    private final HybridTimestamp commitTimestamp;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final int tableId;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID txId;

    private TableWriteIntentSwitchReplicaRequestImpl(boolean commit,
            HybridTimestamp commitTimestamp, ReplicationGroupIdMessage groupId, int tableId,
            HybridTimestamp timestamp, UUID txId) {
        this.commit = commit;
        this.commitTimestamp = commitTimestamp;
        this.groupId = groupId;
        this.tableId = tableId;
        this.timestamp = timestamp;
        this.txId = txId;
    }

    @Override
    public boolean commit() {
        return commit;
    }

    @Override
    public HybridTimestamp commitTimestamp() {
        return commitTimestamp;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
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
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return TableWriteIntentSwitchReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TableWriteIntentSwitchReplicaRequestImpl.class, this);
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
        var otherMessage = (TableWriteIntentSwitchReplicaRequestImpl)other;
        return Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.txId, otherMessage.txId) && this.commit == otherMessage.commit && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.commit, this.tableId, this.commitTimestamp, this.groupId, this.timestamp, this.txId);
        return result;
    }

    @Override
    public TableWriteIntentSwitchReplicaRequestImpl clone() {
        try {
            return (TableWriteIntentSwitchReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TableWriteIntentSwitchReplicaRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (groupId != null) groupId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (groupId != null) groupId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements TableWriteIntentSwitchReplicaRequestBuilder {
        private boolean commit;

        private HybridTimestamp commitTimestamp;

        private ReplicationGroupIdMessage groupId;

        private int tableId;

        private HybridTimestamp timestamp;

        private UUID txId;

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder commit(boolean commit) {
            this.commit = commit;
            return this;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder commitTimestamp(
                HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder groupId(
                ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequestBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public boolean commit() {
            return commit;
        }

        @Override
        public HybridTimestamp commitTimestamp() {
            return commitTimestamp;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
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
        public UUID txId() {
            return txId;
        }

        @Override
        public TableWriteIntentSwitchReplicaRequest build() {
            return new TableWriteIntentSwitchReplicaRequestImpl(commit, commitTimestamp, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), tableId, timestamp, Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
