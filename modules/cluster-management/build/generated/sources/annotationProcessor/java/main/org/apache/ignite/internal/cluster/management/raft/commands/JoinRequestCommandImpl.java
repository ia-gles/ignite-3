package org.apache.ignite.internal.cluster.management.raft.commands;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.cluster.management.ClusterTag;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JoinRequestCommandImpl implements JoinRequestCommand, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 43;

    @IgniteToStringInclude
    private final ClusterTag clusterTag;

    @IgniteToStringInclude
    private final ClusterNodeMessage node;

    @IgniteToStringInclude
    private final String version;

    private JoinRequestCommandImpl(ClusterTag clusterTag, ClusterNodeMessage node, String version) {
        this.clusterTag = clusterTag;
        this.node = node;
        this.version = version;
    }

    @Override
    public ClusterTag clusterTag() {
        return clusterTag;
    }

    @Override
    public ClusterNodeMessage node() {
        return node;
    }

    @Override
    public String version() {
        return version;
    }

    @Override
    public MessageSerializer serializer() {
        return JoinRequestCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JoinRequestCommandImpl.class, this);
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
        var otherMessage = (JoinRequestCommandImpl)other;
        return Objects.equals(this.clusterTag, otherMessage.clusterTag) && Objects.equals(this.node, otherMessage.node) && Objects.equals(this.version, otherMessage.version);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.clusterTag, this.node, this.version);
        return result;
    }

    @Override
    public JoinRequestCommandImpl clone() {
        try {
            return (JoinRequestCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JoinRequestCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterTag != null) clusterTag.prepareMarshal(usedDescriptors, marshaller);
        if (node != null) node.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clusterTag != null) clusterTag.unmarshal(marshaller, descriptorsObj);
        if (node != null) node.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements JoinRequestCommandBuilder {
        private ClusterTag clusterTag;

        private ClusterNodeMessage node;

        private String version;

        @Override
        public JoinRequestCommandBuilder clusterTag(ClusterTag clusterTag) {
            Objects.requireNonNull(clusterTag, "clusterTag is not marked @Nullable");
            this.clusterTag = clusterTag;
            return this;
        }

        @Override
        public JoinRequestCommandBuilder node(ClusterNodeMessage node) {
            Objects.requireNonNull(node, "node is not marked @Nullable");
            this.node = node;
            return this;
        }

        @Override
        public JoinRequestCommandBuilder version(String version) {
            Objects.requireNonNull(version, "version is not marked @Nullable");
            this.version = version;
            return this;
        }

        @Override
        public ClusterTag clusterTag() {
            return clusterTag;
        }

        @Override
        public ClusterNodeMessage node() {
            return node;
        }

        @Override
        public String version() {
            return version;
        }

        @Override
        public JoinRequestCommand build() {
            return new JoinRequestCommandImpl(Objects.requireNonNull(clusterTag, "clusterTag is not marked @Nullable"), Objects.requireNonNull(node, "node is not marked @Nullable"), Objects.requireNonNull(version, "version is not marked @Nullable"));
        }
    }
}
