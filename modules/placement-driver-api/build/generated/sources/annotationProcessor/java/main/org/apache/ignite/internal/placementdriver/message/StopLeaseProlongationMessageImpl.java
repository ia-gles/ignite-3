package org.apache.ignite.internal.placementdriver.message;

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

public class StopLeaseProlongationMessageImpl implements StopLeaseProlongationMessage, Cloneable {
    public static final short GROUP_TYPE = 11;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private ReplicationGroupId groupId;

    private byte[] groupIdByteArray;

    @IgniteToStringInclude
    private final String redirectProposal;

    private StopLeaseProlongationMessageImpl(ReplicationGroupId groupId, byte[] groupIdByteArray,
            String redirectProposal) {
        if (groupId == null && groupIdByteArray == null) {
            throw new NullPointerException("groupId is not marked @Nullable");
        }
        this.groupId = groupId;
        this.groupIdByteArray = groupIdByteArray;
        this.redirectProposal = redirectProposal;
    }

    byte[] groupIdByteArray() {
        return groupIdByteArray;
    }

    @Override
    public ReplicationGroupId groupId() {
        return groupId;
    }

    @Override
    public String redirectProposal() {
        return redirectProposal;
    }

    @Override
    public MessageSerializer serializer() {
        return StopLeaseProlongationMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StopLeaseProlongationMessageImpl.class, this);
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
        var otherMessage = (StopLeaseProlongationMessageImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.redirectProposal, otherMessage.redirectProposal);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.redirectProposal);
        return result;
    }

    @Override
    public StopLeaseProlongationMessageImpl clone() {
        try {
            return (StopLeaseProlongationMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StopLeaseProlongationMessageBuilder builder() {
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

    private static class Builder implements StopLeaseProlongationMessageBuilder {
        private ReplicationGroupId groupId;

        private byte[] groupIdByteArray;

        private String redirectProposal;

        @Override
        public StopLeaseProlongationMessageBuilder groupId(ReplicationGroupId groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public StopLeaseProlongationMessageBuilder groupIdByteArray(byte[] groupIdByteArray) {
            this.groupIdByteArray = groupIdByteArray;
            return this;
        }

        @Override
        public StopLeaseProlongationMessageBuilder redirectProposal(String redirectProposal) {
            this.redirectProposal = redirectProposal;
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
        public String redirectProposal() {
            return redirectProposal;
        }

        @Override
        public StopLeaseProlongationMessage build() {
            return new StopLeaseProlongationMessageImpl(groupId, groupIdByteArray, redirectProposal);
        }
    }
}
