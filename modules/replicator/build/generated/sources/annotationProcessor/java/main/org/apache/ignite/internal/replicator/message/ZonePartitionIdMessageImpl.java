package org.apache.ignite.internal.replicator.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ZonePartitionIdMessageImpl implements ZonePartitionIdMessage, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 43;

    @IgniteToStringInclude
    private final int partitionId;

    @IgniteToStringInclude
    private final int zoneId;

    private ZonePartitionIdMessageImpl(int partitionId, int zoneId) {
        this.partitionId = partitionId;
        this.zoneId = zoneId;
    }

    @Override
    public int partitionId() {
        return partitionId;
    }

    @Override
    public int zoneId() {
        return zoneId;
    }

    @Override
    public MessageSerializer serializer() {
        return ZonePartitionIdMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ZonePartitionIdMessageImpl.class, this);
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
        var otherMessage = (ZonePartitionIdMessageImpl)other;
        return this.partitionId == otherMessage.partitionId && this.zoneId == otherMessage.zoneId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.partitionId, this.zoneId);
        return result;
    }

    @Override
    public ZonePartitionIdMessageImpl clone() {
        try {
            return (ZonePartitionIdMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ZonePartitionIdMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ZonePartitionIdMessageBuilder {
        private int partitionId;

        private int zoneId;

        @Override
        public ZonePartitionIdMessageBuilder partitionId(int partitionId) {
            this.partitionId = partitionId;
            return this;
        }

        @Override
        public ZonePartitionIdMessageBuilder zoneId(int zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public int partitionId() {
            return partitionId;
        }

        @Override
        public int zoneId() {
            return zoneId;
        }

        @Override
        public ZonePartitionIdMessage build() {
            return new ZonePartitionIdMessageImpl(partitionId, zoneId);
        }
    }
}
