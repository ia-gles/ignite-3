package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class UpdateMinimumActiveTxBeginTimeReplicaRequestImpl implements UpdateMinimumActiveTxBeginTimeReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 26;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final long timestamp;

    private UpdateMinimumActiveTxBeginTimeReplicaRequestImpl(ReplicationGroupIdMessage groupId,
            long timestamp) {
        this.groupId = groupId;
        this.timestamp = timestamp;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public long timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(UpdateMinimumActiveTxBeginTimeReplicaRequestImpl.class, this);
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
        var otherMessage = (UpdateMinimumActiveTxBeginTimeReplicaRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && this.timestamp == otherMessage.timestamp;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.timestamp, this.groupId);
        return result;
    }

    @Override
    public UpdateMinimumActiveTxBeginTimeReplicaRequestImpl clone() {
        try {
            return (UpdateMinimumActiveTxBeginTimeReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder builder() {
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

    private static class Builder implements UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder {
        private ReplicationGroupIdMessage groupId;

        private long timestamp;

        @Override
        public UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder groupId(
                ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public long timestamp() {
            return timestamp;
        }

        @Override
        public UpdateMinimumActiveTxBeginTimeReplicaRequest build() {
            return new UpdateMinimumActiveTxBeginTimeReplicaRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), timestamp);
        }
    }
}
