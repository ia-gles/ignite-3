package org.apache.ignite.internal.partition.replicator.network.replication;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Arrays;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ChangePeersAndLearnersAsyncReplicaRequestImpl implements ChangePeersAndLearnersAsyncReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 28;

    @IgniteToStringInclude
    private final Long enlistmentConsistencyToken;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final byte[] pendingAssignments;

    private ChangePeersAndLearnersAsyncReplicaRequestImpl(Long enlistmentConsistencyToken,
            ReplicationGroupIdMessage groupId, byte[] pendingAssignments) {
        this.enlistmentConsistencyToken = enlistmentConsistencyToken;
        this.groupId = groupId;
        this.pendingAssignments = pendingAssignments;
    }

    @Override
    public Long enlistmentConsistencyToken() {
        return enlistmentConsistencyToken;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public byte[] pendingAssignments() {
        return pendingAssignments;
    }

    @Override
    public MessageSerializer serializer() {
        return ChangePeersAndLearnersAsyncReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ChangePeersAndLearnersAsyncReplicaRequestImpl.class, this);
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
        var otherMessage = (ChangePeersAndLearnersAsyncReplicaRequestImpl)other;
        return Objects.equals(this.enlistmentConsistencyToken, otherMessage.enlistmentConsistencyToken) && Objects.equals(this.groupId, otherMessage.groupId) && Arrays.equals(this.pendingAssignments, otherMessage.pendingAssignments);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.enlistmentConsistencyToken, this.groupId);
        result = 31 * result + Arrays.hashCode(this.pendingAssignments);
        return result;
    }

    @Override
    public ChangePeersAndLearnersAsyncReplicaRequestImpl clone() {
        try {
            return (ChangePeersAndLearnersAsyncReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ChangePeersAndLearnersAsyncReplicaRequestBuilder builder() {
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

    private static class Builder implements ChangePeersAndLearnersAsyncReplicaRequestBuilder {
        private Long enlistmentConsistencyToken;

        private ReplicationGroupIdMessage groupId;

        private byte[] pendingAssignments;

        @Override
        public ChangePeersAndLearnersAsyncReplicaRequestBuilder enlistmentConsistencyToken(
                Long enlistmentConsistencyToken) {
            Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable");
            this.enlistmentConsistencyToken = enlistmentConsistencyToken;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncReplicaRequestBuilder groupId(
                ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncReplicaRequestBuilder pendingAssignments(
                byte[] pendingAssignments) {
            Objects.requireNonNull(pendingAssignments, "pendingAssignments is not marked @Nullable");
            this.pendingAssignments = pendingAssignments;
            return this;
        }

        @Override
        public Long enlistmentConsistencyToken() {
            return enlistmentConsistencyToken;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public byte[] pendingAssignments() {
            return pendingAssignments;
        }

        @Override
        public ChangePeersAndLearnersAsyncReplicaRequest build() {
            return new ChangePeersAndLearnersAsyncReplicaRequestImpl(Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable"), Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(pendingAssignments, "pendingAssignments is not marked @Nullable"));
        }
    }
}
