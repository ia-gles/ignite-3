package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class EnlistedPartitionGroupMessageImpl implements EnlistedPartitionGroupMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 20;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final Set<Integer> tableIds;

    private EnlistedPartitionGroupMessageImpl(ReplicationGroupIdMessage groupId,
            Set<Integer> tableIds) {
        this.groupId = groupId;
        this.tableIds = tableIds;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public Set<Integer> tableIds() {
        return tableIds;
    }

    @Override
    public MessageSerializer serializer() {
        return EnlistedPartitionGroupMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(EnlistedPartitionGroupMessageImpl.class, this);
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
        var otherMessage = (EnlistedPartitionGroupMessageImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.tableIds, otherMessage.tableIds);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.tableIds);
        return result;
    }

    @Override
    public EnlistedPartitionGroupMessageImpl clone() {
        try {
            return (EnlistedPartitionGroupMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static EnlistedPartitionGroupMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (groupId != null) groupId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (groupId != null) groupId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements EnlistedPartitionGroupMessageBuilder {
        private ReplicationGroupIdMessage groupId;

        private Set<Integer> tableIds;

        @Override
        public EnlistedPartitionGroupMessageBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public EnlistedPartitionGroupMessageBuilder tableIds(Set<Integer> tableIds) {
            Objects.requireNonNull(tableIds, "tableIds is not marked @Nullable");
            this.tableIds = tableIds;
            return this;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public Set<Integer> tableIds() {
            return tableIds;
        }

        @Override
        public EnlistedPartitionGroupMessage build() {
            return new EnlistedPartitionGroupMessageImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(tableIds, "tableIds is not marked @Nullable"));
        }
    }
}
