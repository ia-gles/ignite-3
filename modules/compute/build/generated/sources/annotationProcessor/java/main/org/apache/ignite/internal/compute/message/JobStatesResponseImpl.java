package org.apache.ignite.internal.compute.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.compute.JobState;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JobStatesResponseImpl implements JobStatesResponse, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 12;

    @IgniteToStringInclude
    private Collection<JobState> states;

    private byte[] statesByteArray;

    @IgniteToStringInclude
    private Throwable throwable;

    private byte[] throwableByteArray;

    private JobStatesResponseImpl(Collection<JobState> states, byte[] statesByteArray,
            Throwable throwable, byte[] throwableByteArray) {
        this.states = states;
        this.statesByteArray = statesByteArray;
        this.throwable = throwable;
        this.throwableByteArray = throwableByteArray;
    }

    byte[] statesByteArray() {
        return statesByteArray;
    }

    @Override
    public Collection<JobState> states() {
        return states;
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
        return JobStatesResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobStatesResponseImpl.class, this);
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
        var otherMessage = (JobStatesResponseImpl)other;
        return Objects.equals(this.states, otherMessage.states) && Objects.equals(this.throwable, otherMessage.throwable);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.states, this.throwable);
        return result;
    }

    @Override
    public JobStatesResponseImpl clone() {
        try {
            return (JobStatesResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobStatesResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject statesByteArraymo = marshaller.marshal(states);
        usedDescriptors.addAll(statesByteArraymo.usedDescriptorIds());
        statesByteArray = statesByteArraymo.bytes();

        MarshalledObject throwableByteArraymo = marshaller.marshal(throwable);
        usedDescriptors.addAll(throwableByteArraymo.usedDescriptorIds());
        throwableByteArray = throwableByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        states = marshaller.unmarshal(statesByteArray, descriptorsObj);
        statesByteArray = null;
        throwable = marshaller.unmarshal(throwableByteArray, descriptorsObj);
        throwableByteArray = null;
    }

    private static class Builder implements JobStatesResponseBuilder {
        private Collection<JobState> states;

        private byte[] statesByteArray;

        private Throwable throwable;

        private byte[] throwableByteArray;

        @Override
        public JobStatesResponseBuilder states(Collection<JobState> states) {
            this.states = states;
            return this;
        }

        @Override
        public JobStatesResponseBuilder statesByteArray(byte[] statesByteArray) {
            this.statesByteArray = statesByteArray;
            return this;
        }

        @Override
        public JobStatesResponseBuilder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        @Override
        public JobStatesResponseBuilder throwableByteArray(byte[] throwableByteArray) {
            this.throwableByteArray = throwableByteArray;
            return this;
        }

        @Override
        public Collection<JobState> states() {
            return states;
        }

        @Override
        public byte[] statesByteArray() {
            return statesByteArray;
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
        public JobStatesResponse build() {
            return new JobStatesResponseImpl(states, statesByteArray, throwable, throwableByteArray);
        }
    }
}
