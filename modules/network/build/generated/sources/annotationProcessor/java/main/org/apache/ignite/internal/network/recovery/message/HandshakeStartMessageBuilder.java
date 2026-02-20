package org.apache.ignite.internal.network.recovery.message;

import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.network.message.ClusterNodeMessage;
import org.jetbrains.annotations.Nullable;

public interface HandshakeStartMessageBuilder {
    HandshakeStartMessageBuilder productName(String productName);

    String productName();

    HandshakeStartMessageBuilder productVersion(String productVersion);

    String productVersion();

    HandshakeStartMessageBuilder serverClusterId(@Nullable UUID serverClusterId);

    @Nullable UUID serverClusterId();

    HandshakeStartMessageBuilder serverNode(ClusterNodeMessage serverNode);

    ClusterNodeMessage serverNode();

    HandshakeStartMessage build();
}
