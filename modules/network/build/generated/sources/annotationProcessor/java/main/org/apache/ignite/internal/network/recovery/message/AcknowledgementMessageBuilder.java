package org.apache.ignite.internal.network.recovery.message;

public interface AcknowledgementMessageBuilder {
    AcknowledgementMessageBuilder receivedMessages(long receivedMessages);

    long receivedMessages();

    AcknowledgementMessage build();
}
