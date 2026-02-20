package org.apache.ignite.internal.network.recovery.message;

import java.lang.String;

public interface HandshakeRejectedMessageBuilder {
    HandshakeRejectedMessageBuilder message(String message);

    String message();

    HandshakeRejectedMessageBuilder reasonString(String reasonString);

    String reasonString();

    HandshakeRejectedMessage build();
}
