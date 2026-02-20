package org.apache.ignite.internal.cluster.management.raft.commands;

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

public class NodesLeaveCommandImpl implements NodesLeaveCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 45;

    @IgniteToStringInclude
    private final Set<ClusterNodeMessage> nodes;

    private NodesLeaveCommandImpl(Set<ClusterNodeMessage> nodes) {
        this.nodes = nodes;
    }

    @Override
    public Set<ClusterNodeMessage> nodes() {
        return nodes;
    }

    @Override
    public MessageSerializer serializer() {
        return NodesLeaveCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(NodesLeaveCommandImpl.class, this);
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
        var otherMessage = (NodesLeaveCommandImpl)other;
        return Objects.equals(this.nodes, otherMessage.nodes);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.nodes);
        return result;
    }

    @Override
    public NodesLeaveCommandImpl clone() {
        try {
            return (NodesLeaveCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static NodesLeaveCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (nodes != null) {
            for (ClusterNodeMessage obj : nodes) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (nodes != null) {
            for (ClusterNodeMessage obj : nodes) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements NodesLeaveCommandBuilder {
        private Set<ClusterNodeMessage> nodes;

        @Override
        public NodesLeaveCommandBuilder nodes(Set<ClusterNodeMessage> nodes) {
            Objects.requireNonNull(nodes, "nodes is not marked @Nullable");
            this.nodes = nodes;
            return this;
        }

        @Override
        public Set<ClusterNodeMessage> nodes() {
            return nodes;
        }

        @Override
        public NodesLeaveCommand build() {
            return new NodesLeaveCommandImpl(Objects.requireNonNull(nodes, "nodes is not marked @Nullable"));
        }
    }
}
