package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CoalescedHeartbeatResponseImpl implements RpcRequests.CoalescedHeartbeatResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3016;

    @IgniteToStringInclude
    private final Collection<Message> messages;

    private CoalescedHeartbeatResponseImpl(Collection<Message> messages) {
        this.messages = messages;
    }

    @Override
    public Collection<Message> messages() {
        return messages;
    }

    @Override
    public MessageSerializer serializer() {
        return CoalescedHeartbeatResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CoalescedHeartbeatResponseImpl.class, this);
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
        var otherMessage = (CoalescedHeartbeatResponseImpl)other;
        return Objects.equals(this.messages, otherMessage.messages);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.messages);
        return result;
    }

    @Override
    public CoalescedHeartbeatResponseImpl clone() {
        try {
            return (CoalescedHeartbeatResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CoalescedHeartbeatResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messages != null) {
            for (Message obj : messages) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messages != null) {
            for (Message obj : messages) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements CoalescedHeartbeatResponseBuilder {
        private Collection<Message> messages;

        @Override
        public CoalescedHeartbeatResponseBuilder messages(Collection<Message> messages) {
            Objects.requireNonNull(messages, "messages is not marked @Nullable");
            this.messages = messages;
            return this;
        }

        @Override
        public Collection<Message> messages() {
            return messages;
        }

        @Override
        public RpcRequests.CoalescedHeartbeatResponse build() {
            return new CoalescedHeartbeatResponseImpl(Objects.requireNonNull(messages, "messages is not marked @Nullable"));
        }
    }
}
