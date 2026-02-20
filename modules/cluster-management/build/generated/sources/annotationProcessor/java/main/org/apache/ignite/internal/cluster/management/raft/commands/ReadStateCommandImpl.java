package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class ReadStateCommandImpl implements ReadStateCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 41;

    private ReadStateCommandImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return ReadStateCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadStateCommandImpl.class, this);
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
        return ReadStateCommandImpl.class.hashCode();
    }

    @Override
    public ReadStateCommandImpl clone() {
        try {
            return (ReadStateCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadStateCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ReadStateCommandBuilder {
        @Override
        public ReadStateCommand build() {
            return new ReadStateCommandImpl();
        }
    }
}
