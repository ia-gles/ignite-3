package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class PrepareInitCompleteMessageImpl implements PrepareInitCompleteMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 10;

    private PrepareInitCompleteMessageImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return PrepareInitCompleteMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(PrepareInitCompleteMessageImpl.class, this);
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
        return PrepareInitCompleteMessageImpl.class.hashCode();
    }

    @Override
    public PrepareInitCompleteMessageImpl clone() {
        try {
            return (PrepareInitCompleteMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static PrepareInitCompleteMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements PrepareInitCompleteMessageBuilder {
        @Override
        public PrepareInitCompleteMessage build() {
            return new PrepareInitCompleteMessageImpl();
        }
    }
}
