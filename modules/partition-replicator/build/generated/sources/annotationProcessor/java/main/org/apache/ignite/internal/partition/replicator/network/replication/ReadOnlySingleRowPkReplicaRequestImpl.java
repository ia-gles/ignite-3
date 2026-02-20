package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ReadOnlySingleRowPkReplicaRequestImpl implements ReadOnlySingleRowPkReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private final UUID coordinatorId;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final ByteBuffer primaryKey;

    @IgniteToStringInclude
    private final HybridTimestamp readTimestamp;

    @IgniteToStringInclude
    private final RequestType requestType;

    @IgniteToStringInclude
    private final int schemaVersion;

    @IgniteToStringInclude
    private final int tableId;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private final UUID transactionId;

    private ReadOnlySingleRowPkReplicaRequestImpl(UUID coordinatorId,
            ReplicationGroupIdMessage groupId, ByteBuffer primaryKey, HybridTimestamp readTimestamp,
            RequestType requestType, int schemaVersion, int tableId, HybridTimestamp timestamp,
            UUID transactionId) {
        this.coordinatorId = coordinatorId;
        this.groupId = groupId;
        this.primaryKey = primaryKey;
        this.readTimestamp = readTimestamp;
        this.requestType = requestType;
        this.schemaVersion = schemaVersion;
        this.tableId = tableId;
        this.timestamp = timestamp;
        this.transactionId = transactionId;
    }

    @Override
    public UUID coordinatorId() {
        return coordinatorId;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public ByteBuffer primaryKey() {
        return primaryKey;
    }

    @Override
    public HybridTimestamp readTimestamp() {
        return readTimestamp;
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
        return ReadOnlySingleRowPkReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadOnlySingleRowPkReplicaRequestImpl.class, this);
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
        var otherMessage = (ReadOnlySingleRowPkReplicaRequestImpl)other;
        return Objects.equals(this.coordinatorId, otherMessage.coordinatorId) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.primaryKey, otherMessage.primaryKey) && Objects.equals(this.readTimestamp, otherMessage.readTimestamp) && Objects.equals(this.requestType, otherMessage.requestType) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.transactionId, otherMessage.transactionId) && this.schemaVersion == otherMessage.schemaVersion && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.schemaVersion, this.tableId, this.coordinatorId, this.groupId, this.primaryKey, this.readTimestamp, this.requestType, this.timestamp, this.transactionId);
        return result;
    }

    @Override
    public ReadOnlySingleRowPkReplicaRequestImpl clone() {
        try {
            return (ReadOnlySingleRowPkReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadOnlySingleRowPkReplicaRequestBuilder builder() {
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

    private static class Builder implements ReadOnlySingleRowPkReplicaRequestBuilder {
        private UUID coordinatorId;

        private ReplicationGroupIdMessage groupId;

        private ByteBuffer primaryKey;

        private HybridTimestamp readTimestamp;

        private RequestType requestType;

        private int schemaVersion;

        private int tableId;

        private HybridTimestamp timestamp;

        private UUID transactionId;

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder coordinatorId(UUID coordinatorId) {
            this.coordinatorId = coordinatorId;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder primaryKey(ByteBuffer primaryKey) {
            Objects.requireNonNull(primaryKey, "primaryKey is not marked @Nullable");
            this.primaryKey = primaryKey;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder readTimestamp(
                HybridTimestamp readTimestamp) {
            Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable");
            this.readTimestamp = readTimestamp;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder requestType(RequestType requestType) {
            Objects.requireNonNull(requestType, "requestType is not marked @Nullable");
            this.requestType = requestType;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder schemaVersion(int schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public ReadOnlySingleRowPkReplicaRequestBuilder transactionId(UUID transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        @Override
        public UUID coordinatorId() {
            return coordinatorId;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public ByteBuffer primaryKey() {
            return primaryKey;
        }

        @Override
        public HybridTimestamp readTimestamp() {
            return readTimestamp;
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
        public ReadOnlySingleRowPkReplicaRequest build() {
            return new ReadOnlySingleRowPkReplicaRequestImpl(coordinatorId, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(primaryKey, "primaryKey is not marked @Nullable"), Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable"), Objects.requireNonNull(requestType, "requestType is not marked @Nullable"), schemaVersion, tableId, timestamp, transactionId);
        }
    }
}
