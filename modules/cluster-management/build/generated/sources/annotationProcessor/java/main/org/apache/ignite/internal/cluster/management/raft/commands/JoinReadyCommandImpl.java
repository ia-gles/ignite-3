package org.apache.ignite.internal.cluster.management.raft.commands;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JoinReadyCommandImpl implements JoinReadyCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 44;

    @IgniteToStringInclude
    private final ClusterNodeMessage node;

    private JoinReadyCommandImpl(ClusterNodeMessage node) {
        this.node = node;
    }

    @Override
    public ClusterNodeMessage node() {
        return node;
    }

    @Override
    public MessageSerializer serializer() {
        return JoinReadyCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JoinReadyCommandImpl.class, this);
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
        var otherMessage = (JoinReadyCommandImpl)other;
        return Objects.equals(this.node, otherMessage.node);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.node);
        return result;
    }

    @Override
    public JoinReadyCommandImpl clone() {
        try {
            return (JoinReadyCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JoinReadyCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (node != null) node.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (node != null) node.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements JoinReadyCommandBuilder {
        private ClusterNodeMessage node;

        @Override
        public JoinReadyCommandBuilder node(ClusterNodeMessage node) {
            Objects.requireNonNull(node, "node is not marked @Nullable");
            this.node = node;
            return this;
        }

        @Override
        public ClusterNodeMessage node() {
            return node;
        }

        @Override
        public JoinReadyCommand build() {
            return new JoinReadyCommandImpl(Objects.requireNonNull(node, "node is not marked @Nullable"));
        }
    }
}
