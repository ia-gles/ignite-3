package org.apache.ignite.internal.disaster.system.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class StartMetastorageRepairRequestImpl implements StartMetastorageRepairRequest, Cloneable {
    public static final short GROUP_TYPE = 15;

    public static final short TYPE = 2;

    private StartMetastorageRepairRequestImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return StartMetastorageRepairRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StartMetastorageRepairRequestImpl.class, this);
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
        return StartMetastorageRepairRequestImpl.class.hashCode();
    }

    @Override
    public StartMetastorageRepairRequestImpl clone() {
        try {
            return (StartMetastorageRepairRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StartMetastorageRepairRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StartMetastorageRepairRequestBuilder {
        @Override
        public StartMetastorageRepairRequest build() {
            return new StartMetastorageRepairRequestImpl();
        }
    }
}
