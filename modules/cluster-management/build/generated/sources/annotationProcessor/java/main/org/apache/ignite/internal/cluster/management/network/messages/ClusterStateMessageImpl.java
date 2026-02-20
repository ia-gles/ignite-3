package org.apache.ignite.internal.cluster.management.network.messages;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.cluster.management.ClusterState;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ClusterStateMessageImpl implements ClusterStateMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final ClusterState clusterState;

    private ClusterStateMessageImpl(ClusterState clusterState) {
        this.clusterState = clusterState;
    }

    @Override
    public ClusterState clusterState() {
        return clusterState;
    }

    @Override
    public MessageSerializer serializer() {
        return ClusterStateMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ClusterStateMessageImpl.class, this);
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
        var otherMessage = (ClusterStateMessageImpl)other;
        return Objects.equals(this.clusterState, otherMessage.clusterState);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterState);
        return result;
    }

    @Override
    public ClusterStateMessageImpl clone() {
        try {
            return (ClusterStateMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ClusterStateMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterState != null) clusterState.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterState != null) clusterState.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements ClusterStateMessageBuilder {
        private ClusterState clusterState;

        @Override
        public ClusterStateMessageBuilder clusterState(ClusterState clusterState) {
            Objects.requireNonNull(clusterState, "clusterState is not marked @Nullable");
            this.clusterState = clusterState;
            return this;
        }

        @Override
        public ClusterState clusterState() {
            return clusterState;
        }

        @Override
        public ClusterStateMessage build() {
            return new ClusterStateMessageImpl(Objects.requireNonNull(clusterState, "clusterState is not marked @Nullable"));
        }
    }
}
