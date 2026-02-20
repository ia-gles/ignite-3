package org.apache.ignite.internal.compute.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class JobStatesRequestImpl implements JobStatesRequest, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 11;

    private JobStatesRequestImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return JobStatesRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobStatesRequestImpl.class, this);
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
        return JobStatesRequestImpl.class.hashCode();
    }

    @Override
    public JobStatesRequestImpl clone() {
        try {
            return (JobStatesRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobStatesRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements JobStatesRequestBuilder {
        @Override
        public JobStatesRequest build() {
            return new JobStatesRequestImpl();
        }
    }
}
