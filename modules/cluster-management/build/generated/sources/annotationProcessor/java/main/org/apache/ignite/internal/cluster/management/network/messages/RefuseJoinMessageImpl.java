package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class RefuseJoinMessageImpl implements RefuseJoinMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 8;

    @IgniteToStringInclude
    private final String reason;

    private RefuseJoinMessageImpl(String reason) {
        this.reason = reason;
    }

    @Override
    public String reason() {
        return reason;
    }

    @Override
    public MessageSerializer serializer() {
        return RefuseJoinMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RefuseJoinMessageImpl.class, this);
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
        var otherMessage = (RefuseJoinMessageImpl)other;
        return Objects.equals(this.reason, otherMessage.reason);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.reason);
        return result;
    }

    @Override
    public RefuseJoinMessageImpl clone() {
        try {
            return (RefuseJoinMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RefuseJoinMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RefuseJoinMessageBuilder {
        private String reason;

        @Override
        public RefuseJoinMessageBuilder reason(String reason) {
            Objects.requireNonNull(reason, "reason is not marked @Nullable");
            this.reason = reason;
            return this;
        }

        @Override
        public String reason() {
            return reason;
        }

        @Override
        public RefuseJoinMessage build() {
            return new RefuseJoinMessageImpl(Objects.requireNonNull(reason, "reason is not marked @Nullable"));
        }
    }
}
