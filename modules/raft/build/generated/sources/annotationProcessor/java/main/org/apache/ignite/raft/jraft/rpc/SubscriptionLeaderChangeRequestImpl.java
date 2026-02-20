package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.ReplicationGroupId;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SubscriptionLeaderChangeRequestImpl implements CliRequests.SubscriptionLeaderChangeRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1019;

    @IgniteToStringInclude
    private ReplicationGroupId groupId;

    private byte[] groupIdByteArray;

    @IgniteToStringInclude
    private final boolean subscribe;

    private SubscriptionLeaderChangeRequestImpl(ReplicationGroupId groupId, byte[] groupIdByteArray,
            boolean subscribe) {
        if (groupId == null && groupIdByteArray == null) {
            throw new NullPointerException("groupId is not marked @Nullable");
        }
        this.groupId = groupId;
        this.groupIdByteArray = groupIdByteArray;
        this.subscribe = subscribe;
    }

    byte[] groupIdByteArray() {
        return groupIdByteArray;
    }

    @Override
    public ReplicationGroupId groupId() {
        return groupId;
    }

    @Override
    public boolean subscribe() {
        return subscribe;
    }

    @Override
    public MessageSerializer serializer() {
        return SubscriptionLeaderChangeRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SubscriptionLeaderChangeRequestImpl.class, this);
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
        var otherMessage = (SubscriptionLeaderChangeRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && this.subscribe == otherMessage.subscribe;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.subscribe, this.groupId);
        return result;
    }

    @Override
    public SubscriptionLeaderChangeRequestImpl clone() {
        try {
            return (SubscriptionLeaderChangeRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SubscriptionLeaderChangeRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject groupIdByteArraymo = marshaller.marshal(groupId);
        usedDescriptors.addAll(groupIdByteArraymo.usedDescriptorIds());
        groupIdByteArray = groupIdByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        groupId = marshaller.unmarshal(groupIdByteArray, descriptorsObj);
        groupIdByteArray = null;
    }

    private static class Builder implements SubscriptionLeaderChangeRequestBuilder {
        private ReplicationGroupId groupId;

        private byte[] groupIdByteArray;

        private boolean subscribe;

        @Override
        public SubscriptionLeaderChangeRequestBuilder groupId(ReplicationGroupId groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public SubscriptionLeaderChangeRequestBuilder groupIdByteArray(byte[] groupIdByteArray) {
            this.groupIdByteArray = groupIdByteArray;
            return this;
        }

        @Override
        public SubscriptionLeaderChangeRequestBuilder subscribe(boolean subscribe) {
            this.subscribe = subscribe;
            return this;
        }

        @Override
        public ReplicationGroupId groupId() {
            return groupId;
        }

        @Override
        public byte[] groupIdByteArray() {
            return groupIdByteArray;
        }

        @Override
        public boolean subscribe() {
            return subscribe;
        }

        @Override
        public CliRequests.SubscriptionLeaderChangeRequest build() {
            return new SubscriptionLeaderChangeRequestImpl(groupId, groupIdByteArray, subscribe);
        }
    }
}
