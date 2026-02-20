package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class GetCurrentRevisionsCommandImpl implements GetCurrentRevisionsCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 33;

    private GetCurrentRevisionsCommandImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return GetCurrentRevisionsCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetCurrentRevisionsCommandImpl.class, this);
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
        return GetCurrentRevisionsCommandImpl.class.hashCode();
    }

    @Override
    public GetCurrentRevisionsCommandImpl clone() {
        try {
            return (GetCurrentRevisionsCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetCurrentRevisionsCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetCurrentRevisionsCommandBuilder {
        @Override
        public GetCurrentRevisionsCommand build() {
            return new GetCurrentRevisionsCommandImpl();
        }
    }
}
