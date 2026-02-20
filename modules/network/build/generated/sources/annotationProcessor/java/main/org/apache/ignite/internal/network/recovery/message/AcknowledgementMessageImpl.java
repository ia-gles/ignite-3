package org.apache.ignite.internal.network.recovery.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class AcknowledgementMessageImpl implements AcknowledgementMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private final long receivedMessages;

    private AcknowledgementMessageImpl(long receivedMessages) {
        this.receivedMessages = receivedMessages;
    }

    @Override
    public long receivedMessages() {
        return receivedMessages;
    }

    @Override
    public MessageSerializer serializer() {
        return AcknowledgementMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(AcknowledgementMessageImpl.class, this);
    }

    @Override
    public short messageType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        var otherMessage = (AcknowledgementMessageImpl)other;
        return this.receivedMessages == otherMessage.receivedMessages;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.receivedMessages);
        return result;
    }

    @Override
    public AcknowledgementMessageImpl clone() {
        try {
            return (AcknowledgementMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static AcknowledgementMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements AcknowledgementMessageBuilder {
        private long receivedMessages;

        @Override
        public AcknowledgementMessageBuilder receivedMessages(long receivedMessages) {
            this.receivedMessages = receivedMessages;
            return this;
        }

        @Override
        public long receivedMessages() {
            return receivedMessages;
        }

        @Override
        public AcknowledgementMessage build() {
            return new AcknowledgementMessageImpl(receivedMessages);
        }
    }
}
