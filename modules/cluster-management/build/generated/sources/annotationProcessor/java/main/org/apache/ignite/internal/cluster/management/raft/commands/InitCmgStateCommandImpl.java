package org.apache.ignite.internal.cluster.management.raft.commands;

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

public class InitCmgStateCommandImpl implements InitCmgStateCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 40;

    @IgniteToStringInclude
    private final ClusterState clusterState;

    @IgniteToStringInclude
    private final ClusterNodeMessage node;

    private InitCmgStateCommandImpl(ClusterState clusterState, ClusterNodeMessage node) {
        this.clusterState = clusterState;
        this.node = node;
    }

    @Override
    public ClusterState clusterState() {
        return clusterState;
    }

    @Override
    public ClusterNodeMessage node() {
        return node;
    }

    @Override
    public MessageSerializer serializer() {
        return InitCmgStateCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InitCmgStateCommandImpl.class, this);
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
        var otherMessage = (InitCmgStateCommandImpl)other;
        return Objects.equals(this.clusterState, otherMessage.clusterState) && Objects.equals(this.node, otherMessage.node);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterState, this.node);
        return result;
    }

    @Override
    public InitCmgStateCommandImpl clone() {
        try {
            return (InitCmgStateCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InitCmgStateCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterState != null) clusterState.prepareMarshal(usedDescriptors, marshaller);
        if (node != null) node.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterState != null) clusterState.unmarshal(marshaller, descriptorsObj);
        if (node != null) node.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements InitCmgStateCommandBuilder {
        private ClusterState clusterState;

        private ClusterNodeMessage node;

        @Override
        public InitCmgStateCommandBuilder clusterState(ClusterState clusterState) {
            Objects.requireNonNull(clusterState, "clusterState is not marked @Nullable");
            this.clusterState = clusterState;
            return this;
        }

        @Override
        public InitCmgStateCommandBuilder node(ClusterNodeMessage node) {
            Objects.requireNonNull(node, "node is not marked @Nullable");
            this.node = node;
            return this;
        }

        @Override
        public ClusterState clusterState() {
            return clusterState;
        }

        @Override
        public ClusterNodeMessage node() {
            return node;
        }

        @Override
        public InitCmgStateCommand build() {
            return new InitCmgStateCommandImpl(Objects.requireNonNull(clusterState, "clusterState is not marked @Nullable"), Objects.requireNonNull(node, "node is not marked @Nullable"));
        }
    }
}
