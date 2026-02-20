package org.apache.ignite.internal.deployunit.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class StopDeployResponseImpl implements StopDeployResponse, Cloneable {
    public static final short GROUP_TYPE = 10;

    public static final short TYPE = 3;

    private StopDeployResponseImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return StopDeployResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StopDeployResponseImpl.class, this);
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
        return StopDeployResponseImpl.class.hashCode();
    }

    @Override
    public StopDeployResponseImpl clone() {
        try {
            return (StopDeployResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StopDeployResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StopDeployResponseBuilder {
        @Override
        public StopDeployResponse build() {
            return new StopDeployResponseImpl();
        }
    }
}
