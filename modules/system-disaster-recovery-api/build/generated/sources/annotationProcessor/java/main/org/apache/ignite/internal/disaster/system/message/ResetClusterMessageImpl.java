package org.apache.ignite.internal.disaster.system.message;

import java.lang.Cloneable;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringExclude;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ResetClusterMessageImpl implements ResetClusterMessage, Cloneable {
    public static final short GROUP_TYPE = 15;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final UUID clusterId;

    @IgniteToStringInclude
    private final String clusterName;

    @IgniteToStringInclude
    private final String conductor;

    @IgniteToStringInclude
    private final Set<String> currentMetaStorageNodes;

    @IgniteToStringInclude
    private final List<UUID> formerClusterIds;

    @IgniteToStringExclude
    private final String initialClusterConfiguration;

    @IgniteToStringInclude
    private final Integer metastorageReplicationFactor;

    @IgniteToStringInclude
    private final Set<String> newCmgNodes;

    @IgniteToStringInclude
    private final Set<String> participatingNodes;

    private ResetClusterMessageImpl(UUID clusterId, String clusterName, String conductor,
            Set<String> currentMetaStorageNodes, List<UUID> formerClusterIds,
            String initialClusterConfiguration, Integer metastorageReplicationFactor,
            Set<String> newCmgNodes, Set<String> participatingNodes) {
        this.clusterId = clusterId;
        this.clusterName = clusterName;
        this.conductor = conductor;
        this.currentMetaStorageNodes = currentMetaStorageNodes;
        this.formerClusterIds = formerClusterIds;
        this.initialClusterConfiguration = initialClusterConfiguration;
        this.metastorageReplicationFactor = metastorageReplicationFactor;
        this.newCmgNodes = newCmgNodes;
        this.participatingNodes = participatingNodes;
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
    public String conductor() {
        return conductor;
    }

    @Override
    public Set<String> currentMetaStorageNodes() {
        return currentMetaStorageNodes;
    }

    @Override
    public List<UUID> formerClusterIds() {
        return formerClusterIds;
    }

    @Override
    public String initialClusterConfiguration() {
        return initialClusterConfiguration;
    }

    @Override
    public Integer metastorageReplicationFactor() {
        return metastorageReplicationFactor;
    }

    @Override
    public Set<String> newCmgNodes() {
        return newCmgNodes;
    }

    @Override
    public Set<String> participatingNodes() {
        return participatingNodes;
    }

    @Override
    public MessageSerializer serializer() {
        return ResetClusterMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ResetClusterMessageImpl.class, this);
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
        var otherMessage = (ResetClusterMessageImpl)other;
        return Objects.equals(this.clusterId, otherMessage.clusterId) && Objects.equals(this.clusterName, otherMessage.clusterName) && Objects.equals(this.conductor, otherMessage.conductor) && Objects.equals(this.currentMetaStorageNodes, otherMessage.currentMetaStorageNodes) && Objects.equals(this.formerClusterIds, otherMessage.formerClusterIds) && Objects.equals(this.initialClusterConfiguration, otherMessage.initialClusterConfiguration) && Objects.equals(this.metastorageReplicationFactor, otherMessage.metastorageReplicationFactor) && Objects.equals(this.newCmgNodes, otherMessage.newCmgNodes) && Objects.equals(this.participatingNodes, otherMessage.participatingNodes);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterId, this.clusterName, this.conductor, this.currentMetaStorageNodes, this.formerClusterIds, this.initialClusterConfiguration, this.metastorageReplicationFactor, this.newCmgNodes, this.participatingNodes);
        return result;
    }

    @Override
    public ResetClusterMessageImpl clone() {
        try {
            return (ResetClusterMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ResetClusterMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ResetClusterMessageBuilder {
        private UUID clusterId;

        private String clusterName;

        private String conductor;

        private Set<String> currentMetaStorageNodes;

        private List<UUID> formerClusterIds;

        private String initialClusterConfiguration;

        private Integer metastorageReplicationFactor;

        private Set<String> newCmgNodes;

        private Set<String> participatingNodes;

        @Override
        public ResetClusterMessageBuilder clusterId(UUID clusterId) {
            Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable");
            this.clusterId = clusterId;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder clusterName(String clusterName) {
            Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable");
            this.clusterName = clusterName;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder conductor(String conductor) {
            this.conductor = conductor;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder currentMetaStorageNodes(
                Set<String> currentMetaStorageNodes) {
            Objects.requireNonNull(currentMetaStorageNodes, "currentMetaStorageNodes is not marked @Nullable");
            this.currentMetaStorageNodes = currentMetaStorageNodes;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder formerClusterIds(List<UUID> formerClusterIds) {
            Objects.requireNonNull(formerClusterIds, "formerClusterIds is not marked @Nullable");
            this.formerClusterIds = formerClusterIds;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder initialClusterConfiguration(
                String initialClusterConfiguration) {
            this.initialClusterConfiguration = initialClusterConfiguration;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder metastorageReplicationFactor(
                Integer metastorageReplicationFactor) {
            this.metastorageReplicationFactor = metastorageReplicationFactor;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder newCmgNodes(Set<String> newCmgNodes) {
            Objects.requireNonNull(newCmgNodes, "newCmgNodes is not marked @Nullable");
            this.newCmgNodes = newCmgNodes;
            return this;
        }

        @Override
        public ResetClusterMessageBuilder participatingNodes(Set<String> participatingNodes) {
            this.participatingNodes = participatingNodes;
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
        public String conductor() {
            return conductor;
        }

        @Override
        public Set<String> currentMetaStorageNodes() {
            return currentMetaStorageNodes;
        }

        @Override
        public List<UUID> formerClusterIds() {
            return formerClusterIds;
        }

        @Override
        public String initialClusterConfiguration() {
            return initialClusterConfiguration;
        }

        @Override
        public Integer metastorageReplicationFactor() {
            return metastorageReplicationFactor;
        }

        @Override
        public Set<String> newCmgNodes() {
            return newCmgNodes;
        }

        @Override
        public Set<String> participatingNodes() {
            return participatingNodes;
        }

        @Override
        public ResetClusterMessage build() {
            return new ResetClusterMessageImpl(Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable"), Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable"), conductor, Objects.requireNonNull(currentMetaStorageNodes, "currentMetaStorageNodes is not marked @Nullable"), Objects.requireNonNull(formerClusterIds, "formerClusterIds is not marked @Nullable"), initialClusterConfiguration, metastorageReplicationFactor, Objects.requireNonNull(newCmgNodes, "newCmgNodes is not marked @Nullable"), participatingNodes);
        }
    }
}
