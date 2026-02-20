package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteStringifier;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tostring.SizeOnlyStringifier;

public class ReadOnlyMultiRowPkReplicaRequestImpl implements ReadOnlyMultiRowPkReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 8;

    @IgniteToStringInclude
    private final UUID coordinatorId;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteStringifier(
            name = "primaryKeys.size",
            value = SizeOnlyStringifier.class
    )
    private final List<ByteBuffer> primaryKeys;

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

    private ReadOnlyMultiRowPkReplicaRequestImpl(UUID coordinatorId,
            ReplicationGroupIdMessage groupId, List<ByteBuffer> primaryKeys,
            HybridTimestamp readTimestamp, RequestType requestType, int schemaVersion, int tableId,
            HybridTimestamp timestamp, UUID transactionId) {
        this.coordinatorId = coordinatorId;
        this.groupId = groupId;
        this.primaryKeys = primaryKeys;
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
    public List<ByteBuffer> primaryKeys() {
        return primaryKeys;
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
        return ReadOnlyMultiRowPkReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadOnlyMultiRowPkReplicaRequestImpl.class, this);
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
        var otherMessage = (ReadOnlyMultiRowPkReplicaRequestImpl)other;
        return Objects.equals(this.coordinatorId, otherMessage.coordinatorId) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.primaryKeys, otherMessage.primaryKeys) && Objects.equals(this.readTimestamp, otherMessage.readTimestamp) && Objects.equals(this.requestType, otherMessage.requestType) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.transactionId, otherMessage.transactionId) && this.schemaVersion == otherMessage.schemaVersion && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.schemaVersion, this.tableId, this.coordinatorId, this.groupId, this.primaryKeys, this.readTimestamp, this.requestType, this.timestamp, this.transactionId);
        return result;
    }

    @Override
    public ReadOnlyMultiRowPkReplicaRequestImpl clone() {
        try {
            return (ReadOnlyMultiRowPkReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadOnlyMultiRowPkReplicaRequestBuilder builder() {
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

    private static class Builder implements ReadOnlyMultiRowPkReplicaRequestBuilder {
        private UUID coordinatorId;

        private ReplicationGroupIdMessage groupId;

        private List<ByteBuffer> primaryKeys;

        private HybridTimestamp readTimestamp;

        private RequestType requestType;

        private int schemaVersion;

        private int tableId;

        private HybridTimestamp timestamp;

        private UUID transactionId;

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder coordinatorId(UUID coordinatorId) {
            this.coordinatorId = coordinatorId;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder primaryKeys(List<ByteBuffer> primaryKeys) {
            Objects.requireNonNull(primaryKeys, "primaryKeys is not marked @Nullable");
            this.primaryKeys = primaryKeys;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder readTimestamp(
                HybridTimestamp readTimestamp) {
            Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable");
            this.readTimestamp = readTimestamp;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder requestType(RequestType requestType) {
            Objects.requireNonNull(requestType, "requestType is not marked @Nullable");
            this.requestType = requestType;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder schemaVersion(int schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public ReadOnlyMultiRowPkReplicaRequestBuilder transactionId(UUID transactionId) {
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
        public List<ByteBuffer> primaryKeys() {
            return primaryKeys;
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
        public ReadOnlyMultiRowPkReplicaRequest build() {
            return new ReadOnlyMultiRowPkReplicaRequestImpl(coordinatorId, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(primaryKeys, "primaryKeys is not marked @Nullable"), Objects.requireNonNull(readTimestamp, "readTimestamp is not marked @Nullable"), Objects.requireNonNull(requestType, "requestType is not marked @Nullable"), schemaVersion, tableId, timestamp, transactionId);
        }
    }
}
