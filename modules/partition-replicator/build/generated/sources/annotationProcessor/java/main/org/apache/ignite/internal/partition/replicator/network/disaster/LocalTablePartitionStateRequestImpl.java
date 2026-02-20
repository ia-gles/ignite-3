package org.apache.ignite.internal.partition.replicator.network.disaster;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalTablePartitionStateRequestImpl implements LocalTablePartitionStateRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 104;

    @IgniteToStringInclude
    private final int catalogVersion;

    @IgniteToStringInclude
    private final Set<ZonePartitionIdMessage> zonePartitionIds;

    private LocalTablePartitionStateRequestImpl(int catalogVersion,
            Set<ZonePartitionIdMessage> zonePartitionIds) {
        this.catalogVersion = catalogVersion;
        this.zonePartitionIds = zonePartitionIds;
    }

    @Override
    public int catalogVersion() {
        return catalogVersion;
    }

    @Override
    public Set<ZonePartitionIdMessage> zonePartitionIds() {
        return zonePartitionIds;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalTablePartitionStateRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalTablePartitionStateRequestImpl.class, this);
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
        var otherMessage = (LocalTablePartitionStateRequestImpl)other;
        return Objects.equals(this.zonePartitionIds, otherMessage.zonePartitionIds) && this.catalogVersion == otherMessage.catalogVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.catalogVersion, this.zonePartitionIds);
        return result;
    }

    @Override
    public LocalTablePartitionStateRequestImpl clone() {
        try {
            return (LocalTablePartitionStateRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalTablePartitionStateRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (zonePartitionIds != null) {
            for (ZonePartitionIdMessage obj : zonePartitionIds) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (zonePartitionIds != null) {
            for (ZonePartitionIdMessage obj : zonePartitionIds) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements LocalTablePartitionStateRequestBuilder {
        private int catalogVersion;

        private Set<ZonePartitionIdMessage> zonePartitionIds;

        @Override
        public LocalTablePartitionStateRequestBuilder catalogVersion(int catalogVersion) {
            this.catalogVersion = catalogVersion;
            return this;
        }

        @Override
        public LocalTablePartitionStateRequestBuilder zonePartitionIds(
                Set<ZonePartitionIdMessage> zonePartitionIds) {
            Objects.requireNonNull(zonePartitionIds, "zonePartitionIds is not marked @Nullable");
            this.zonePartitionIds = zonePartitionIds;
            return this;
        }

        @Override
        public int catalogVersion() {
            return catalogVersion;
        }

        @Override
        public Set<ZonePartitionIdMessage> zonePartitionIds() {
            return zonePartitionIds;
        }

        @Override
        public LocalTablePartitionStateRequest build() {
            return new LocalTablePartitionStateRequestImpl(catalogVersion, Objects.requireNonNull(zonePartitionIds, "zonePartitionIds is not marked @Nullable"));
        }
    }
}
