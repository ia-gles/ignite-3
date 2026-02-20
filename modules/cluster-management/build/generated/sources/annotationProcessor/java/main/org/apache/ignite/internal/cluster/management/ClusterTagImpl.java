package org.apache.ignite.internal.cluster.management;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ClusterTagImpl implements ClusterTag, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 62;

    @IgniteToStringInclude
    private final UUID clusterId;

    @IgniteToStringInclude
    private final String clusterName;

    private ClusterTagImpl(UUID clusterId, String clusterName) {
        this.clusterId = clusterId;
        this.clusterName = clusterName;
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
    public MessageSerializer serializer() {
        return ClusterTagSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ClusterTagImpl.class, this);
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
        var otherMessage = (ClusterTagImpl)other;
        return Objects.equals(this.clusterId, otherMessage.clusterId) && Objects.equals(this.clusterName, otherMessage.clusterName);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterId, this.clusterName);
        return result;
    }

    @Override
    public ClusterTagImpl clone() {
        try {
            return (ClusterTagImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ClusterTagBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ClusterTagBuilder {
        private UUID clusterId;

        private String clusterName;

        @Override
        public ClusterTagBuilder clusterId(UUID clusterId) {
            Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable");
            this.clusterId = clusterId;
            return this;
        }

        @Override
        public ClusterTagBuilder clusterName(String clusterName) {
            Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable");
            this.clusterName = clusterName;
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
        public ClusterTag build() {
            return new ClusterTagImpl(Objects.requireNonNull(clusterId, "clusterId is not marked @Nullable"), Objects.requireNonNull(clusterName, "clusterName is not marked @Nullable"));
        }
    }
}
