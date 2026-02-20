package org.apache.ignite.internal.partition.replicator.network.disaster;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalPartitionStateMessageImpl implements LocalPartitionStateMessage, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 100;

    @IgniteToStringInclude
    private final long estimatedRows;

    @IgniteToStringInclude
    private final long logIndex;

    @IgniteToStringInclude
    private final TablePartitionIdMessage partitionId;

    @IgniteToStringInclude
    private final LocalPartitionStateEnum state;

    @IgniteToStringInclude
    private final ZonePartitionIdMessage zonePartitionId;

    private LocalPartitionStateMessageImpl(long estimatedRows, long logIndex,
            TablePartitionIdMessage partitionId, LocalPartitionStateEnum state,
            ZonePartitionIdMessage zonePartitionId) {
        this.estimatedRows = estimatedRows;
        this.logIndex = logIndex;
        this.partitionId = partitionId;
        this.state = state;
        this.zonePartitionId = zonePartitionId;
    }

    @Override
    public long estimatedRows() {
        return estimatedRows;
    }

    @Override
    public long logIndex() {
        return logIndex;
    }

    @Override
    public TablePartitionIdMessage partitionId() {
        return partitionId;
    }

    @Override
    public LocalPartitionStateEnum state() {
        return state;
    }

    @Override
    public ZonePartitionIdMessage zonePartitionId() {
        return zonePartitionId;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalPartitionStateMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalPartitionStateMessageImpl.class, this);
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
        var otherMessage = (LocalPartitionStateMessageImpl)other;
        return Objects.equals(this.partitionId, otherMessage.partitionId) && Objects.equals(this.state, otherMessage.state) && Objects.equals(this.zonePartitionId, otherMessage.zonePartitionId) && this.estimatedRows == otherMessage.estimatedRows && this.logIndex == otherMessage.logIndex;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.estimatedRows, this.logIndex, this.partitionId, this.state, this.zonePartitionId);
        return result;
    }

    @Override
    public LocalPartitionStateMessageImpl clone() {
        try {
            return (LocalPartitionStateMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalPartitionStateMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitionId != null) partitionId.prepareMarshal(usedDescriptors, marshaller);
        if (zonePartitionId != null) zonePartitionId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitionId != null) partitionId.unmarshal(marshaller, descriptorsObj);
        if (zonePartitionId != null) zonePartitionId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements LocalPartitionStateMessageBuilder {
        private long estimatedRows;

        private long logIndex;

        private TablePartitionIdMessage partitionId;

        private LocalPartitionStateEnum state;

        private ZonePartitionIdMessage zonePartitionId;

        @Override
        public LocalPartitionStateMessageBuilder estimatedRows(long estimatedRows) {
            this.estimatedRows = estimatedRows;
            return this;
        }

        @Override
        public LocalPartitionStateMessageBuilder logIndex(long logIndex) {
            this.logIndex = logIndex;
            return this;
        }

        @Override
        public LocalPartitionStateMessageBuilder partitionId(TablePartitionIdMessage partitionId) {
            this.partitionId = partitionId;
            return this;
        }

        @Override
        public LocalPartitionStateMessageBuilder state(LocalPartitionStateEnum state) {
            Objects.requireNonNull(state, "state is not marked @Nullable");
            this.state = state;
            return this;
        }

        @Override
        public LocalPartitionStateMessageBuilder zonePartitionId(
                ZonePartitionIdMessage zonePartitionId) {
            this.zonePartitionId = zonePartitionId;
            return this;
        }

        @Override
        public long estimatedRows() {
            return estimatedRows;
        }

        @Override
        public long logIndex() {
            return logIndex;
        }

        @Override
        public TablePartitionIdMessage partitionId() {
            return partitionId;
        }

        @Override
        public LocalPartitionStateEnum state() {
            return state;
        }

        @Override
        public ZonePartitionIdMessage zonePartitionId() {
            return zonePartitionId;
        }

        @Override
        public LocalPartitionStateMessage build() {
            return new LocalPartitionStateMessageImpl(estimatedRows, logIndex, partitionId, Objects.requireNonNull(state, "state is not marked @Nullable"), zonePartitionId);
        }
    }
}
