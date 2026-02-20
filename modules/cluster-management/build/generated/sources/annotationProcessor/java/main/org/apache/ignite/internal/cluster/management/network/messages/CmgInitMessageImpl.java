package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CmgInitMessageImpl implements CmgInitMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final UUID clusterId;

    @IgniteToStringInclude
    private final String clusterName;

    @IgniteToStringInclude
    private final Set<String> cmgNodes;

    @IgniteToStringInclude
    private final String initialClusterConfiguration;

    @IgniteToStringInclude
    private final Set<String> metaStorageNodes;

    private CmgInitMessageImpl(UUID clusterId, String clusterName, Set<String> cmgNodes,
            String initialClusterConfiguration, Set<String> metaStorageNodes) {
        this.clusterId = clusterId;
        this.clusterName = clusterName;
        this.cmgNodes = cmgNodes;
        this.initialClusterConfiguration = initialClusterConfiguration;
        this.metaStorageNodes = metaStorageNodes;
    }

    @Override
    public UUID clusterId() {
        return clusterId;
    }

    @Override
    public String clusterName() {
        return clusterName;
    }

    @Override
    public Set<String> cmgNodes() {
        return cmgNodes;
    }

    @Override
    public String initialClusterConfiguration() {
        return initialClusterConfiguration;
    }

    @Override
    public Set<String> metaStorageNodes() {
        return metaStorageNodes;
    }

    @Override
    public MessageSerializer serializer() {
        return CmgInitMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CmgInitMessageImpl.class, this);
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
        var otherMessage = (CmgInitMessageImpl)other;
        return Objects.equals(this.clusterId, otherMessage.clusterId) && Objects.equals(this.clusterName, otherMessage.clusterName) && Objects.equals(this.cmgNodes, otherMessage.cmgNodes) && Objects.equals(this.initialClusterConfiguration, otherMessage.initialClusterConfiguration) && Objects.equals(this.metaStorageNodes, otherMessage.metaStorageNodes);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterId, this.clusterName, this.cmgNodes, this.initialClusterConfiguration, this.metaStorageNodes);
        return result;
    }

    @Override
    public CmgInitMessageImpl clone() {
        try {
            return (CmgInitMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CmgInitMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CmgInitMessageBuilder {
        private UUID clusterId;

        private String clusterName;

        private Set<String> cmgNodes;

        private String initialClusterConfiguration;

        private Set<String> metaStorageNodes;

        @Override
        public CmgInitMessageBuilder clusterId(UUID clusterId) {
            Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable");
            this.clusterId = clusterId;
            return this;
        }

        @Override
        public CmgInitMessageBuilder clusterName(String clusterName) {
            Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable");
            this.clusterName = clusterName;
            return this;
        }

        @Override
        public CmgInitMessageBuilder cmgNodes(Set<String> cmgNodes) {
            Objects.requireNonNull(cmgNodes, "cmgNodes is not marked @Nullable");
            this.cmgNodes = cmgNodes;
            return this;
        }

        @Override
        public CmgInitMessageBuilder initialClusterConfiguration(
                String initialClusterConfiguration) {
            this.initialClusterConfiguration = initialClusterConfiguration;
            return this;
        }

        @Override
        public CmgInitMessageBuilder metaStorageNodes(Set<String> metaStorageNodes) {
            Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable");
            this.metaStorageNodes = metaStorageNodes;
            return this;
        }

        @Override
        public UUID clusterId() {
            return clusterId;
        }

        @Override
        public String clusterName() {
            return clusterName;
        }

        @Override
        public Set<String> cmgNodes() {
            return cmgNodes;
        }

        @Override
        public String initialClusterConfiguration() {
            return initialClusterConfiguration;
        }

        @Override
        public Set<String> metaStorageNodes() {
            return metaStorageNodes;
        }

        @Override
        public CmgInitMessage build() {
            return new CmgInitMessageImpl(Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable"), Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable"), Objects.requireNonNull(cmgNodes, "cmgNodes is not marked @Nullable"), initialClusterConfiguration, Objects.requireNonNull(metaStorageNodes, "metaStorageNodes is not marked @Nullable"));
        }
    }
}
