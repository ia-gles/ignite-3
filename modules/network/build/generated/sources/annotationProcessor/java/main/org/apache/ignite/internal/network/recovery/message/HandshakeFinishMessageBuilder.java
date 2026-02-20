package org.apache.ignite.internal.network.recovery.message;

public interface HandshakeFinishMessageBuilder {
    HandshakeFinishMessageBuilder receivedCount(long receivedCount);

    long receivedCount();

    HandshakeFinishMessage build();
}
