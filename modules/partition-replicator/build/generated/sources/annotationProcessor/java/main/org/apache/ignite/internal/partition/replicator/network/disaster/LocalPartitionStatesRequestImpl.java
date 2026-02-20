package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Cloneable;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalPartitionStatesRequestImpl implements LocalPartitionStatesRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 101;

    @IgniteToStringInclude
    private final int catalogVersion;

    @IgniteToStringInclude
    private final Set<Integer> partitionIds;

    @IgniteToStringInclude
    private final Set<Integer> zoneIds;

    private LocalPartitionStatesRequestImpl(int catalogVersion, Set<Integer> partitionIds,
            Set<Integer> zoneIds) {
        this.catalogVersion = catalogVersion;
        this.partitionIds = partitionIds;
        this.zoneIds = zoneIds;
    }

    @Override
    public int catalogVersion() {
        return catalogVersion;
    }

    @Override
    public Set<Integer> partitionIds() {
        return partitionIds;
    }

    @Override
    public Set<Integer> zoneIds() {
        return zoneIds;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalPartitionStatesRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalPartitionStatesRequestImpl.class, this);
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
        var otherMessage = (LocalPartitionStatesRequestImpl)other;
        return Objects.equals(this.partitionIds, otherMessage.partitionIds) && Objects.equals(this.zoneIds, otherMessage.zoneIds) && this.catalogVersion == otherMessage.catalogVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.catalogVersion, this.partitionIds, this.zoneIds);
        return result;
    }

    @Override
    public LocalPartitionStatesRequestImpl clone() {
        try {
            return (LocalPartitionStatesRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalPartitionStatesRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements LocalPartitionStatesRequestBuilder {
        private int catalogVersion;

        private Set<Integer> partitionIds;

        private Set<Integer> zoneIds;

        @Override
        public LocalPartitionStatesRequestBuilder catalogVersion(int catalogVersion) {
            this.catalogVersion = catalogVersion;
            return this;
        }

        @Override
        public LocalPartitionStatesRequestBuilder partitionIds(Set<Integer> partitionIds) {
            Objects.requireNonNull(partitionIds, "partitionIds is not marked @Nullable");
            this.partitionIds = partitionIds;
            return this;
        }

        @Override
        public LocalPartitionStatesRequestBuilder zoneIds(Set<Integer> zoneIds) {
            Objects.requireNonNull(zoneIds, "zoneIds is not marked @Nullable");
            this.zoneIds = zoneIds;
            return this;
        }

        @Override
        public int catalogVersion() {
            return catalogVersion;
        }

        @Override
        public Set<Integer> partitionIds() {
            return partitionIds;
        }

        @Override
        public Set<Integer> zoneIds() {
            return zoneIds;
        }

        @Override
        public LocalPartitionStatesRequest build() {
            return new LocalPartitionStatesRequestImpl(catalogVersion, Objects.requireNonNull(partitionIds, "partitionIds is not marked @Nullable"), Objects.requireNonNull(zoneIds, "zoneIds is not marked @Nullable"));
        }
    }
}
