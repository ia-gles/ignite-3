package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class SuccessResponseMessageImpl implements SuccessResponseMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 6;

    private SuccessResponseMessageImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return SuccessResponseMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SuccessResponseMessageImpl.class, this);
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
        return true;
    }

    @Override
    public int hashCode() {
        return SuccessResponseMessageImpl.class.hashCode();
    }

    @Override
    public SuccessResponseMessageImpl clone() {
        try {
            return (SuccessResponseMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SuccessResponseMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SuccessResponseMessageBuilder {
        @Override
        public SuccessResponseMessage build() {
            return new SuccessResponseMessageImpl();
        }
    }
}
