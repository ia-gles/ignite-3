package org.apache.ignite.internal.network.recovery.message;

import org.apache.ignite.internal.network.message.ClusterNodeMessage;

public interface HandshakeStartResponseMessageBuilder {
    HandshakeStartResponseMessageBuilder clientNode(ClusterNodeMessage clientNode);

    ClusterNodeMessage clientNode();

    HandshakeStartResponseMessageBuilder connectionId(short connectionId);

    short connectionId();

    HandshakeStartResponseMessageBuilder receivedCount(long receivedCount);

    long receivedCount();

    HandshakeStartResponseMessage build();
}
