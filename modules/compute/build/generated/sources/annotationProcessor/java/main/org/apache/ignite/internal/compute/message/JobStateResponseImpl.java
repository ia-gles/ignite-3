package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import org.apache.ignite.compute.JobState;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JobStateResponseImpl implements JobStateResponse, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 6;

    @IgniteToStringInclude
    private JobState state;

    private byte[] stateByteArray;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private JobStateResponseImpl(JobState state, byte[] stateByteArray, Throwable throwable,
            byte[] throwableByteArray) {
        this.state = state;
        this.stateByteArray = stateByteArray;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    byte[] stateByteArray() {
        return stateByteArray;
    }

    @Override
    public JobState state() {
        return state;
    }

    byte[] throwableByteArray() {
        return throwableByteArray;
    }

    @Override
    public Throwable throwable() {
        return throwable;
    }

    @Override
    public MessageSerializer serializer() {
        return JobStateResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobStateResponseImpl.class, this);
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
        var otherMessage = (JobStateResponseImpl)other;
        return Objects.equals(this.state, otherMessage.state) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.state, this.throwable);
        return result;
    }

    @Override
    public JobStateResponseImpl clone() {
        try {
            return (JobStateResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobStateResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject stateByteArraymo = marshaller.marshal(state);
        usedDescriptors.addAll(stateByteArraymo.usedDescriptorIds());
        stateByteArray = stateByteArraymo.bytes();

        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        state = marshaller.unmarshal(stateByteArray, descriptorsObj);
        stateByteArray = null;
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements JobStateResponseBuilder {
        private JobState state;

        private byte[] stateByteArray;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public JobStateResponseBuilder state(JobState state) {
            this.state = state;
            return this;
        }

        @Override
        public JobStateResponseBuilder stateByteArray(byte[] stateByteArray) {
            this.stateByteArray = stateByteArray;
            return this;
        }

        @Override
        public JobStateResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public JobStateResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public JobState state() {
            return state;
        }

        @Override
        public byte[] stateByteArray() {
            return stateByteArray;
        }

        @Override
        public Throwable throwable() {
            return throwable;
        }

        @Override
        public byte[] throwableByteArray() {
            return throwableByteArray;
        }

        @Override
        public JobStateResponse build() {
            return new JobStateResponseImpl(state, stateByteArray, throwable, throwableByteArray);
        }
    }
}
