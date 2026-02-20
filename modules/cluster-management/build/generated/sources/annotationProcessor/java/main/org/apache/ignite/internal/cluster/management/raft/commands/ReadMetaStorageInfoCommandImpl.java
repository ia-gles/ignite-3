package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class ReadMetaStorageInfoCommandImpl implements ReadMetaStorageInfoCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 66;

    private ReadMetaStorageInfoCommandImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return ReadMetaStorageInfoCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadMetaStorageInfoCommandImpl.class, this);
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
        return ReadMetaStorageInfoCommandImpl.class.hashCode();
    }

    @Override
    public ReadMetaStorageInfoCommandImpl clone() {
        try {
            return (ReadMetaStorageInfoCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadMetaStorageInfoCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ReadMetaStorageInfoCommandBuilder {
        @Override
        public ReadMetaStorageInfoCommand build() {
            return new ReadMetaStorageInfoCommandImpl();
        }
    }
}
