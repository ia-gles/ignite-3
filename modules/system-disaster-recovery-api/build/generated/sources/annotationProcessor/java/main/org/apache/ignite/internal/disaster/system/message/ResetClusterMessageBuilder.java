package org.apache.ignite.internal.disaster.system.message;

import java.lang.Integer;
import java.lang.String;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface ResetClusterMessageBuilder {
    ResetClusterMessageBuilder clusterId(UUID clusterId);

    UUID clusterId();

    ResetClusterMessageBuilder clusterName(String clusterName);

    String clusterName();

    ResetClusterMessageBuilder conductor(@Nullable String conductor);

    @Nullable String conductor();

    ResetClusterMessageBuilder currentMetaStorageNodes(Set<String> currentMetaStorageNodes);

    Set<String> currentMetaStorageNodes();

    ResetClusterMessageBuilder formerClusterIds(List<UUID> formerClusterIds);

    List<UUID> formerClusterIds();

    ResetClusterMessageBuilder initialClusterConfiguration(
            @Nullable String initialClusterConfiguration);

    @Nullable String initialClusterConfiguration();

    ResetClusterMessageBuilder metastorageReplicationFactor(
            @Nullable Integer metastorageReplicationFactor);

    @Nullable Integer metastorageReplicationFactor();

    ResetClusterMessageBuilder newCmgNodes(Set<String> newCmgNodes);

    Set<String> newCmgNodes();

    ResetClusterMessageBuilder participatingNodes(@Nullable Set<String> participatingNodes);

    @Nullable Set<String> participatingNodes();

    ResetClusterMessage build();
}
