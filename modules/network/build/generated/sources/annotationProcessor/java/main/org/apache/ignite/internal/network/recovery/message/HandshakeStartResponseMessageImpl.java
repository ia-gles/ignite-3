package org.apache.ignite.internal.network.recovery.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.message.ClusterNodeMessage;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class HandshakeStartResponseMessageImpl implements HandshakeStartResponseMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private final ClusterNodeMessage clientNode;

    @IgniteToStringInclude
    private final short connectionId;

    @IgniteToStringInclude
    private final long receivedCount;

    private HandshakeStartResponseMessageImpl(ClusterNodeMessage clientNode, short connectionId,
            long receivedCount) {
        this.clientNode = clientNode;
        this.connectionId = connectionId;
        this.receivedCount = receivedCount;
    }

    @Override
    public ClusterNodeMessage clientNode() {
        return clientNode;
    }

    @Override
    public short connectionId() {
        return connectionId;
    }

    @Override
    public long receivedCount() {
        return receivedCount;
    }

    @Override
    public MessageSerializer serializer() {
        return HandshakeStartResponseMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(HandshakeStartResponseMessageImpl.class, this);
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
        var otherMessage = (HandshakeStartResponseMessageImpl)other;
        return Objects.equals(this.clientNode, otherMessage.clientNode) && this.connectionId == otherMessage.connectionId && this.receivedCount == otherMessage.receivedCount;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.connectionId, this.receivedCount, this.clientNode);
        return result;
    }

    @Override
    public HandshakeStartResponseMessageImpl clone() {
        try {
            return (HandshakeStartResponseMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static HandshakeStartResponseMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clientNode != null) clientNode.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (clientNode != null) clientNode.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements HandshakeStartResponseMessageBuilder {
        private ClusterNodeMessage clientNode;

        private short connectionId;

        private long receivedCount;

        @Override
        public HandshakeStartResponseMessageBuilder clientNode(ClusterNodeMessage clientNode) {
            Objects.requireNonNull(clientNode, "clientNode is not marked @Nullable");
            this.clientNode = clientNode;
            return this;
        }

        @Override
        public HandshakeStartResponseMessageBuilder connectionId(short connectionId) {
            this.connectionId = connectionId;
            return this;
        }

        @Override
        public HandshakeStartResponseMessageBuilder receivedCount(long receivedCount) {
            this.receivedCount = receivedCount;
            return this;
        }

        @Override
        public ClusterNodeMessage clientNode() {
            return clientNode;
        }

        @Override
        public short connectionId() {
            return connectionId;
        }

        @Override
        public long receivedCount() {
            return receivedCount;
        }

        @Override
        public HandshakeStartResponseMessage build() {
            return new HandshakeStartResponseMessageImpl(Objects.requireNonNull(clientNode, "clientNode is not marked @Nullable"), connectionId, receivedCount);
        }
    }
}
