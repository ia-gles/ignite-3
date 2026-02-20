package org.apache.ignite.internal.cluster.management;

import java.lang.String;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface ClusterStateBuilder {
    ClusterStateBuilder clusterTag(ClusterTag clusterTag);

    ClusterTag clusterTag();

    ClusterStateBuilder cmgNodes(Set<String> cmgNodes);

    Set<String> cmgNodes();

    ClusterStateBuilder formerClusterIds(@Nullable List<UUID> formerClusterIds);

    @Nullable List<UUID> formerClusterIds();

    ClusterStateBuilder initialClusterConfiguration(@Nullable String initialClusterConfiguration);

    @Nullable String initialClusterConfiguration();

    ClusterStateBuilder metaStorageNodes(Set<String> metaStorageNodes);

    Set<String> metaStorageNodes();

    ClusterStateBuilder version(String version);

    String version();

    ClusterState build();
}
