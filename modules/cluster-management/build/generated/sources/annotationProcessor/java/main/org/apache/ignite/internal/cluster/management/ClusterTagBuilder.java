package org.apache.ignite.internal.cluster.management;

import java.lang.String;
import java.util.UUID;

public interface ClusterTagBuilder {
    ClusterTagBuilder clusterId(UUID clusterId);

    UUID clusterId();

    ClusterTagBuilder clusterName(String clusterName);

    String clusterName();

    ClusterTag build();
}
