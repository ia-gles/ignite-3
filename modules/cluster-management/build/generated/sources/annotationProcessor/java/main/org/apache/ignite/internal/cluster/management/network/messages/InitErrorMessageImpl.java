package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class InitErrorMessageImpl implements InitErrorMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private final String cause;

    @IgniteToStringInclude
    private final boolean shouldCancel;

    private InitErrorMessageImpl(String cause, boolean shouldCancel) {
        this.cause = cause;
        this.shouldCancel = shouldCancel;
    }

    @Override
    public String cause() {
        return cause;
    }

    @Override
    public boolean shouldCancel() {
        return shouldCancel;
    }

    @Override
    public MessageSerializer serializer() {
        return InitErrorMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InitErrorMessageImpl.class, this);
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
        var otherMessage = (InitErrorMessageImpl)other;
        return Objects.equals(this.cause, otherMessage.cause) && this.shouldCancel == otherMessage.shouldCancel;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.shouldCancel, this.cause);
        return result;
    }

    @Override
    public InitErrorMessageImpl clone() {
        try {
            return (InitErrorMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InitErrorMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements InitErrorMessageBuilder {
        private String cause;

        private boolean shouldCancel;

        @Override
        public InitErrorMessageBuilder cause(String cause) {
            this.cause = cause;
            return this;
        }

        @Override
        public InitErrorMessageBuilder shouldCancel(boolean shouldCancel) {
            this.shouldCancel = shouldCancel;
            return this;
        }

        @Override
        public String cause() {
            return cause;
        }

        @Override
        public boolean shouldCancel() {
            return shouldCancel;
        }

        @Override
        public InitErrorMessage build() {
            return new InitErrorMessageImpl(cause, shouldCancel);
        }
    }
}
