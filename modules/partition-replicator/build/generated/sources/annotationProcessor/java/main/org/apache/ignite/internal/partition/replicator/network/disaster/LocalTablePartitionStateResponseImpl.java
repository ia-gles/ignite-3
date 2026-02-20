package org.apache.ignite.internal.partition.replicator.network.disaster;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LocalTablePartitionStateResponseImpl implements LocalTablePartitionStateResponse, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 105;

    @IgniteToStringInclude
    private final Set<LocalTablePartitionStateMessage> states;

    private LocalTablePartitionStateResponseImpl(Set<LocalTablePartitionStateMessage> states) {
        this.states = states;
    }

    @Override
    public Set<LocalTablePartitionStateMessage> states() {
        return states;
    }

    @Override
    public MessageSerializer serializer() {
        return LocalTablePartitionStateResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LocalTablePartitionStateResponseImpl.class, this);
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
        var otherMessage = (LocalTablePartitionStateResponseImpl)other;
        return Objects.equals(this.states, otherMessage.states);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.states);
        return result;
    }

    @Override
    public LocalTablePartitionStateResponseImpl clone() {
        try {
            return (LocalTablePartitionStateResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LocalTablePartitionStateResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (states != null) {
            for (LocalTablePartitionStateMessage obj : states) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (states != null) {
            for (LocalTablePartitionStateMessage obj : states) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements LocalTablePartitionStateResponseBuilder {
        private Set<LocalTablePartitionStateMessage> states;

        @Override
        public LocalTablePartitionStateResponseBuilder states(
                Set<LocalTablePartitionStateMessage> states) {
            Objects.requireNonNull(states, "states is not marked @Nullable");
            this.states = states;
            return this;
        }

        @Override
        public Set<LocalTablePartitionStateMessage> states() {
            return states;
        }

        @Override
        public LocalTablePartitionStateResponse build() {
            return new LocalTablePartitionStateResponseImpl(Objects.requireNonNull(states, "states is not marked @Nullable"));
        }
    }
}
