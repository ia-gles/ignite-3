package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class HasDataResponseImpl implements HasDataResponse, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 6;

    @IgniteToStringInclude
    private final String presenceString;

    private HasDataResponseImpl(String presenceString) {
        this.presenceString = presenceString;
    }

    @Override
    public String presenceString() {
        return presenceString;
    }

    @Override
    public MessageSerializer serializer() {
        return HasDataResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(HasDataResponseImpl.class, this);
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
        var otherMessage = (HasDataResponseImpl)other;
        return Objects.equals(this.presenceString, otherMessage.presenceString);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.presenceString);
        return result;
    }

    @Override
    public HasDataResponseImpl clone() {
        try {
            return (HasDataResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static HasDataResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements HasDataResponseBuilder {
        private String presenceString;

        @Override
        public HasDataResponseBuilder presenceString(String presenceString) {
            Objects.requireNonNull(presenceString, "presenceString is not marked @Nullable");
            this.presenceString = presenceString;
            return this;
        }

        @Override
        public String presenceString() {
            return presenceString;
        }

        @Override
        public HasDataResponse build() {
            return new HasDataResponseImpl(Objects.requireNonNull(presenceString, "presenceString is not marked @Nullable"));
        }
    }
}
