package org.apache.ignite.internal.partition.replicator.network.raft;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ResponseEntryImpl implements SnapshotMvDataResponse.ResponseEntry, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 13;

    @IgniteToStringInclude
    private final int commitPartitionId;

    @IgniteToStringInclude
    private final Integer commitTableOrZoneId;

    @IgniteToStringInclude
    private final UUID rowId;

    @IgniteToStringInclude
    private final List<BinaryRowMessage> rowVersions;

    @IgniteToStringInclude
    private final int tableId;

    @IgniteToStringInclude
    private final long[] timestamps;

    @IgniteToStringInclude
    private final UUID txId;

    private ResponseEntryImpl(int commitPartitionId, Integer commitTableOrZoneId, UUID rowId,
            List<BinaryRowMessage> rowVersions, int tableId, long[] timestamps, UUID txId) {
        this.commitPartitionId = commitPartitionId;
        this.commitTableOrZoneId = commitTableOrZoneId;
        this.rowId = rowId;
        this.rowVersions = rowVersions;
        this.tableId = tableId;
        this.timestamps = timestamps;
        this.txId = txId;
    }

    @Override
    public int commitPartitionId() {
        return commitPartitionId;
    }

    @Override
    public Integer commitTableOrZoneId() {
        return commitTableOrZoneId;
    }

    @Override
    public UUID rowId() {
        return rowId;
    }

    @Override
    public List<BinaryRowMessage> rowVersions() {
        return rowVersions;
    }

    @Override
    public int tableId() {
        return tableId;
    }

    @Override
    public long[] timestamps() {
        return timestamps;
    }

    @Override
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return ResponseEntrySerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ResponseEntryImpl.class, this);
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
        var otherMessage = (ResponseEntryImpl)other;
        return Objects.equals(this.commitTableOrZoneId, otherMessage.commitTableOrZoneId) && Objects.equals(this.rowId, otherMessage.rowId) && Objects.equals(this.rowVersions, otherMessage.rowVersions) && Objects.equals(this.txId, otherMessage.txId) && Arrays.equals(this.timestamps, otherMessage.timestamps) && this.commitPartitionId == otherMessage.commitPartitionId && this.tableId == otherMessage.tableId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.commitPartitionId, this.tableId, this.commitTableOrZoneId, this.rowId, this.rowVersions, this.txId);
        result = 31 * result + Arrays.hashCode(this.timestamps);
        return result;
    }

    @Override
    public ResponseEntryImpl clone() {
        try {
            return (ResponseEntryImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ResponseEntryBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (rowVersions != null) {
            for (BinaryRowMessage obj : rowVersions) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (rowVersions != null) {
            for (BinaryRowMessage obj : rowVersions) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements ResponseEntryBuilder {
        private int commitPartitionId;

        private Integer commitTableOrZoneId;

        private UUID rowId;

        private List<BinaryRowMessage> rowVersions;

        private int tableId;

        private long[] timestamps;

        private UUID txId;

        @Override
        public ResponseEntryBuilder commitPartitionId(int commitPartitionId) {
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public ResponseEntryBuilder commitTableOrZoneId(Integer commitTableOrZoneId) {
            this.commitTableOrZoneId = commitTableOrZoneId;
            return this;
        }

        @Override
        public ResponseEntryBuilder rowId(UUID rowId) {
            Objects.requireNonNull(rowId, "rowId is not marked @Nullable");
            this.rowId = rowId;
            return this;
        }

        @Override
        public ResponseEntryBuilder rowVersions(List<BinaryRowMessage> rowVersions) {
            Objects.requireNonNull(rowVersions, "rowVersions is not marked @Nullable");
            this.rowVersions = rowVersions;
            return this;
        }

        @Override
        public ResponseEntryBuilder tableId(int tableId) {
            this.tableId = tableId;
            return this;
        }

        @Override
        public ResponseEntryBuilder timestamps(long[] timestamps) {
            Objects.requireNonNull(timestamps, "timestamps is not marked @Nullable");
            this.timestamps = timestamps;
            return this;
        }

        @Override
        public ResponseEntryBuilder txId(UUID txId) {
            this.txId = txId;
            return this;
        }

        @Override
        public int commitPartitionId() {
            return commitPartitionId;
        }

        @Override
        public Integer commitTableOrZoneId() {
            return commitTableOrZoneId;
        }

        @Override
        public UUID rowId() {
            return rowId;
        }

        @Override
        public List<BinaryRowMessage> rowVersions() {
            return rowVersions;
        }

        @Override
        public int tableId() {
            return tableId;
        }

        @Override
        public long[] timestamps() {
            return timestamps;
        }

        @Override
        public UUID txId() {
            return txId;
        }

        @Override
        public SnapshotMvDataResponse.ResponseEntry build() {
            return new ResponseEntryImpl(commitPartitionId, commitTableOrZoneId, Objects.requireNonNull(rowId, "rowId is not marked @Nullable"), Objects.requireNonNull(rowVersions, "rowVersions is not marked @Nullable"), tableId, Objects.requireNonNull(timestamps, "timestamps is not marked @Nullable"), txId);
        }
    }
}
