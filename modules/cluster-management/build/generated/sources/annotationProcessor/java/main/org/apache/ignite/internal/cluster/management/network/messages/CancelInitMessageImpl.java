package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CancelInitMessageImpl implements CancelInitMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final String reason;

    private CancelInitMessageImpl(String reason) {
        this.reason = reason;
    }

    @Override
    public String reason() {
        return reason;
    }

    @Override
    public MessageSerializer serializer() {
        return CancelInitMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CancelInitMessageImpl.class, this);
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
        var otherMessage = (CancelInitMessageImpl)other;
        return Objects.equals(this.reason, otherMessage.reason);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.reason);
        return result;
    }

    @Override
    public CancelInitMessageImpl clone() {
        try {
            return (CancelInitMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CancelInitMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CancelInitMessageBuilder {
        private String reason;

        @Override
        public CancelInitMessageBuilder reason(String reason) {
            this.reason = reason;
            return this;
        }

        @Override
        public String reason() {
            return reason;
        }

        @Override
        public CancelInitMessage build() {
            return new CancelInitMessageImpl(reason);
        }
    }
}
