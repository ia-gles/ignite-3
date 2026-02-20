package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class InitCompleteMessageImpl implements InitCompleteMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 3;

    private InitCompleteMessageImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return InitCompleteMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InitCompleteMessageImpl.class, this);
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
        return InitCompleteMessageImpl.class.hashCode();
    }

    @Override
    public InitCompleteMessageImpl clone() {
        try {
            return (InitCompleteMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InitCompleteMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements InitCompleteMessageBuilder {
        @Override
        public InitCompleteMessage build() {
            return new InitCompleteMessageImpl();
        }
    }
}
