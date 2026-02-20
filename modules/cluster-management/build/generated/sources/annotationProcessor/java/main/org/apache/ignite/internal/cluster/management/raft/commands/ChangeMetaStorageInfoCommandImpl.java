package org.apache.ignite.internal.cluster.management.raft.commands;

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

public class ChangeMetaStorageInfoCommandImpl implements ChangeMetaStorageInfoCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 47;

    @IgniteToStringInclude
    private final Set<String> metaStorageNodes;

    @IgniteToStringInclude
    private final Long metastorageRepairingConfigIndex;

    private ChangeMetaStorageInfoCommandImpl(Set<String> metaStorageNodes,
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
        return ChangeMetaStorageInfoCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ChangeMetaStorageInfoCommandImpl.class, this);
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
        var otherMessage = (ChangeMetaStorageInfoCommandImpl)other;
        return Objects.equals(this.metaStorageNodes, otherMessage.metaStorageNodes) && Objects.equals(this.metastorageRepairingConfigIndex, otherMessage.metastorageRepairingConfigIndex);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.metaStorageNodes, this.metastorageRepairingConfigIndex);
        return result;
    }

    @Override
    public ChangeMetaStorageInfoCommandImpl clone() {
        try {
            return (ChangeMetaStorageInfoCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ChangeMetaStorageInfoCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ChangeMetaStorageInfoCommandBuilder {
        private Set<String> metaStorageNodes;

        private Long metastorageRepairingConfigIndex;

        @Override
        public ChangeMetaStorageInfoCommandBuilder metaStorageNodes(Set<String> metaStorageNodes) {
            Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable");
            this.metaStorageNodes = metaStorageNodes;
            return this;
        }

        @Override
        public ChangeMetaStorageInfoCommandBuilder metastorageRepairingConfigIndex(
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
        public ChangeMetaStorageInfoCommand build() {
            return new ChangeMetaStorageInfoCommandImpl(Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable"), metastorageRepairingConfigIndex);
        }
    }
}
