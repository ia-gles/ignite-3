package org.apache.ignite.internal.network.recovery.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class HandshakeFinishMessageImpl implements HandshakeFinishMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final long receivedCount;

    private HandshakeFinishMessageImpl(long receivedCount) {
        this.receivedCount = receivedCount;
    }

    @Override
    public long receivedCount() {
        return receivedCount;
    }

    @Override
    public MessageSerializer serializer() {
        return HandshakeFinishMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(HandshakeFinishMessageImpl.class, this);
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
        var otherMessage = (HandshakeFinishMessageImpl)other;
        return this.receivedCount == otherMessage.receivedCount;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.receivedCount);
        return result;
    }

    @Override
    public HandshakeFinishMessageImpl clone() {
        try {
            return (HandshakeFinishMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static HandshakeFinishMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements HandshakeFinishMessageBuilder {
        private long receivedCount;

        @Override
        public HandshakeFinishMessageBuilder receivedCount(long receivedCount) {
            this.receivedCount = receivedCount;
            return this;
        }

        @Override
        public long receivedCount() {
            return receivedCount;
        }

        @Override
        public HandshakeFinishMessage build() {
            return new HandshakeFinishMessageImpl(receivedCount);
        }
    }
}
