package org.apache.ignite.internal.cluster.management;

import java.lang.Cloneable;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class MetaStorageInfoImpl implements MetaStorageInfo, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private final Set<String> metaStorageNodes;

    @IgniteToStringInclude
    private final Long metastorageRepairingConfigIndex;

    private MetaStorageInfoImpl(Set<String> metaStorageNodes,
            Long metastorageRepairingConfigIndex) {
        this.metaStorageNodes = metaStorageNodes;
        this.metastorageRepairingConfigIndex = metastorageRepairingConfigIndex;
    }

    @Override
    public Set<String> metaStorageNodes() {
        return metaStorageNodes;
    }

    @Override
    public Long metastorageRepairingConfigIndex() {
        return metastorageRepairingConfigIndex;
    }

    @Override
    public MessageSerializer serializer() {
        return MetaStorageInfoSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MetaStorageInfoImpl.class, this);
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
        var otherMessage = (MetaStorageInfoImpl)other;
        return Objects.equals(this.metaStorageNodes, otherMessage.metaStorageNodes) && Objects.equals(this.metastorageRepairingConfigIndex, otherMessage.metastorageRepairingConfigIndex);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.metaStorageNodes, this.metastorageRepairingConfigIndex);
        return result;
    }

    @Override
    public MetaStorageInfoImpl clone() {
        try {
            return (MetaStorageInfoImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MetaStorageInfoBuilder builder() {
        return new Builder();
    }

    private static class Builder implements MetaStorageInfoBuilder {
        private Set<String> metaStorageNodes;

        private Long metastorageRepairingConfigIndex;

        @Override
        public MetaStorageInfoBuilder metaStorageNodes(Set<String> metaStorageNodes) {
            Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable");
            this.metaStorageNodes = metaStorageNodes;
            return this;
        }

        @Override
        public MetaStorageInfoBuilder metastorageRepairingConfigIndex(
                Long metastorageRepairingConfigIndex) {
            this.metastorageRepairingConfigIndex = metastorageRepairingConfigIndex;
            return this;
        }

        @Override
        public Set<String> metaStorageNodes() {
            return metaStorageNodes;
        }

        @Override
        public Long metastorageRepairingConfigIndex() {
            return metastorageRepairingConfigIndex;
        }

        @Override
        public MetaStorageInfo build() {
            return new MetaStorageInfoImpl(Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable"), metastorageRepairingConfigIndex);
        }
    }
}
