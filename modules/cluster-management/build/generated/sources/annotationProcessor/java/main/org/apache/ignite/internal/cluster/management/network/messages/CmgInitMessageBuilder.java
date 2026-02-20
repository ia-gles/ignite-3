package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.String;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface CmgInitMessageBuilder {
    CmgInitMessageBuilder clusterId(UUID clusterId);

    UUID clusterId();

    CmgInitMessageBuilder clusterName(String clusterName);

    String clusterName();

    CmgInitMessageBuilder cmgNodes(Set<String> cmgNodes);

    Set<String> cmgNodes();

    CmgInitMessageBuilder initialClusterConfiguration(@Nullable String initialClusterConfiguration);

    @Nullable String initialClusterConfiguration();

    CmgInitMessageBuilder metaStorageNodes(Set<String> metaStorageNodes);

    Set<String> metaStorageNodes();

    CmgInitMessage build();
}
