package org.apache.ignite.internal.placementdriver.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.ReplicationGroupId;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LeaseGrantedMessageImpl implements LeaseGrantedMessage, Cloneable {
    public static final short GROUP_TYPE = 11;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final boolean force;

    @IgniteToStringInclude
    private ReplicationGroupId groupId;

    private byte[] groupIdByteArray;

    @IgniteToStringInclude
    private final HybridTimestamp leaseExpirationTime;

    @IgniteToStringInclude
    private final HybridTimestamp leaseStartTime;

    private LeaseGrantedMessageImpl(boolean force, ReplicationGroupId groupId,
            byte[] groupIdByteArray, HybridTimestamp leaseExpirationTime,
            HybridTimestamp leaseStartTime) {
        this.force = force;
        if (groupId == null && groupIdByteArray == null) {
            throw new NullPointerException("groupId is not marked @Nullable");
        }
        this.groupId = groupId;
        this.groupIdByteArray = groupIdByteArray;
        this.leaseExpirationTime = leaseExpirationTime;
        this.leaseStartTime = leaseStartTime;
    }

    @Override
    public boolean force() {
        return force;
    }

    byte[] groupIdByteArray() {
        return groupIdByteArray;
    }

    @Override
    public ReplicationGroupId groupId() {
        return groupId;
    }

    @Override
    public HybridTimestamp leaseExpirationTime() {
        return leaseExpirationTime;
    }

    @Override
    public HybridTimestamp leaseStartTime() {
        return leaseStartTime;
    }

    @Override
    public MessageSerializer serializer() {
        return LeaseGrantedMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LeaseGrantedMessageImpl.class, this);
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
        var otherMessage = (LeaseGrantedMessageImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.leaseExpirationTime, otherMessage.leaseExpirationTime) && Objects.equals(this.leaseStartTime, otherMessage.leaseStartTime) && this.force == otherMessage.force;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.force, this.groupId, this.leaseExpirationTime, this.leaseStartTime);
        return result;
    }

    @Override
    public LeaseGrantedMessageImpl clone() {
        try {
            return (LeaseGrantedMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LeaseGrantedMessageBuilder builder() {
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

    private static class Builder implements LeaseGrantedMessageBuilder {
        private boolean force;

        private ReplicationGroupId groupId;

        private byte[] groupIdByteArray;

        private HybridTimestamp leaseExpirationTime;

        private HybridTimestamp leaseStartTime;

        @Override
        public LeaseGrantedMessageBuilder force(boolean force) {
            this.force = force;
            return this;
        }

        @Override
        public LeaseGrantedMessageBuilder groupId(ReplicationGroupId groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public LeaseGrantedMessageBuilder groupIdByteArray(byte[] groupIdByteArray) {
            this.groupIdByteArray = groupIdByteArray;
            return this;
        }

        @Override
        public LeaseGrantedMessageBuilder leaseExpirationTime(HybridTimestamp leaseExpirationTime) {
            Objects.requireNonNull(leaseExpirationTime, "leaseExpirationTime is not marked @Nullable");
            this.leaseExpirationTime = leaseExpirationTime;
            return this;
        }

        @Override
        public LeaseGrantedMessageBuilder leaseStartTime(HybridTimestamp leaseStartTime) {
            Objects.requireNonNull(leaseStartTime, "leaseStartTime is not marked @Nullable");
            this.leaseStartTime = leaseStartTime;
            return this;
        }

        @Override
        public boolean force() {
            return force;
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
        public HybridTimestamp leaseExpirationTime() {
            return leaseExpirationTime;
        }

        @Override
        public HybridTimestamp leaseStartTime() {
            return leaseStartTime;
        }

        @Override
        public LeaseGrantedMessage build() {
            return new LeaseGrantedMessageImpl(force, groupId, groupIdByteArray, Objects.requireNonNull(leaseExpirationTime, "leaseExpirationTime is not marked @Nullable"), Objects.requireNonNull(leaseStartTime, "leaseStartTime is not marked @Nullable"));
        }
    }
}
