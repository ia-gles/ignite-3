package org.apache.ignite.internal.network.message;

import java.lang.String;
import java.util.UUID;

public interface ClusterNodeMessageBuilder {
    ClusterNodeMessageBuilder host(String host);

    String host();

    ClusterNodeMessageBuilder id(UUID id);

    UUID id();

    ClusterNodeMessageBuilder name(String name);

    String name();

    ClusterNodeMessageBuilder port(int port);

    int port();

    ClusterNodeMessage build();
}
