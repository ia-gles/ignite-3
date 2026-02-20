package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.String;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface ClusterNodeMessageBuilder {
    ClusterNodeMessageBuilder host(String host);

    String host();

    ClusterNodeMessageBuilder id(UUID id);

    UUID id();

    ClusterNodeMessageBuilder name(String name);

    String name();

    ClusterNodeMessageBuilder port(int port);

    int port();

    ClusterNodeMessageBuilder storageProfiles(@Nullable List<String> storageProfiles);

    @Nullable List<String> storageProfiles();

    ClusterNodeMessageBuilder systemAttributes(@Nullable Map<String, String> systemAttributes);

    @Nullable Map<String, String> systemAttributes();

    ClusterNodeMessageBuilder userAttributes(@Nullable Map<String, String> userAttributes);

    @Nullable Map<String, String> userAttributes();

    ClusterNodeMessage build();
}
