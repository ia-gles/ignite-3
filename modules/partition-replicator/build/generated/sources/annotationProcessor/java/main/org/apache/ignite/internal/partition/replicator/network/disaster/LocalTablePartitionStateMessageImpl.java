package org.apache.ignite.internal.partition.replicator.network.disaster;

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
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalTablePartitionStateMessageImpl implements LocalTablePartitionStateMessage, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 103;

    @IgniteToStringInclude
    private final Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap;

    private LocalTablePartitionStateMessageImpl(
            Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap) {
        this.tablePartitionIdToEstimatedRowsMap = tablePartitionIdToEstimatedRowsMap;
    }

    @Override
    public Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap() {
        return tablePartitionIdToEstimatedRowsMap;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalTablePartitionStateMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalTablePartitionStateMessageImpl.class, this);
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
        var otherMessage = (LocalTablePartitionStateMessageImpl)other;
        return Objects.equals(this.tablePartitionIdToEstimatedRowsMap, otherMessage.tablePartitionIdToEstimatedRowsMap);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.tablePartitionIdToEstimatedRowsMap);
        return result;
    }

    @Override
    public LocalTablePartitionStateMessageImpl clone() {
        try {
            return (LocalTablePartitionStateMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalTablePartitionStateMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (tablePartitionIdToEstimatedRowsMap != null) {
            Set<Map.Entry<TablePartitionIdMessage, Long>> tablePartitionIdToEstimatedRowsMapEntrySet = tablePartitionIdToEstimatedRowsMap.entrySet();
            for (Map.Entry<TablePartitionIdMessage, Long> entry : tablePartitionIdToEstimatedRowsMapEntrySet) {
                TablePartitionIdMessage key = entry.getKey();
                Long value = entry.getValue();
                if (key != null) key.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (tablePartitionIdToEstimatedRowsMap != null) {
            Set<Map.Entry<TablePartitionIdMessage, Long>> tablePartitionIdToEstimatedRowsMapEntrySet = tablePartitionIdToEstimatedRowsMap.entrySet();
            for (Map.Entry<TablePartitionIdMessage, Long> entry : tablePartitionIdToEstimatedRowsMapEntrySet) {
                TablePartitionIdMessage key = entry.getKey();
                Long value = entry.getValue();
                if (key != null) key.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements LocalTablePartitionStateMessageBuilder {
        private Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap;

        @Override
        public LocalTablePartitionStateMessageBuilder tablePartitionIdToEstimatedRowsMap(
                Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap) {
            Objects.requireNonNull(tablePartitionIdToEstimatedRowsMap, "tablePartitionIdToEstimatedRowsMap is not marked @Nullable");
            this.tablePartitionIdToEstimatedRowsMap = tablePartitionIdToEstimatedRowsMap;
            return this;
        }

        @Override
        public Map<TablePartitionIdMessage, Long> tablePartitionIdToEstimatedRowsMap() {
            return tablePartitionIdToEstimatedRowsMap;
        }

        @Override
        public LocalTablePartitionStateMessage build() {
            return new LocalTablePartitionStateMessageImpl(Objects.requireNonNull(tablePartitionIdToEstimatedRowsMap, "tablePartitionIdToEstimatedRowsMap is not marked @Nullable"));
        }
    }
}
