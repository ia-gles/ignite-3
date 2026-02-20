package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class ReadLogicalTopologyCommandImpl implements ReadLogicalTopologyCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 42;

    private ReadLogicalTopologyCommandImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return ReadLogicalTopologyCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadLogicalTopologyCommandImpl.class, this);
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
        return ReadLogicalTopologyCommandImpl.class.hashCode();
    }

    @Override
    public ReadLogicalTopologyCommandImpl clone() {
        try {
            return (ReadLogicalTopologyCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadLogicalTopologyCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ReadLogicalTopologyCommandBuilder {
        @Override
        public ReadLogicalTopologyCommand build() {
            return new ReadLogicalTopologyCommandImpl();
        }
    }
}
