package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class VacuumTxStateReplicaRequestImpl implements VacuumTxStateReplicaRequest, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 12;

    @IgniteToStringInclude
    private final Long enlistmentConsistencyToken;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    @IgniteToStringInclude
    private final Set<UUID> transactionIds;

    private VacuumTxStateReplicaRequestImpl(Long enlistmentConsistencyToken,
            ReplicationGroupIdMessage groupId, Set<UUID> transactionIds) {
        this.enlistmentConsistencyToken = enlistmentConsistencyToken;
        this.groupId = groupId;
        this.transactionIds = transactionIds;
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
    public Set<UUID> transactionIds() {
        return transactionIds;
    }

    @Override
    public MessageSerializer serializer() {
        return VacuumTxStateReplicaRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(VacuumTxStateReplicaRequestImpl.class, this);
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
        var otherMessage = (VacuumTxStateReplicaRequestImpl)other;
        return Objects.equals(this.enlistmentConsistencyToken, otherMessage.enlistmentConsistencyToken) && Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.transactionIds, otherMessage.transactionIds);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.enlistmentConsistencyToken, this.groupId, this.transactionIds);
        return result;
    }

    @Override
    public VacuumTxStateReplicaRequestImpl clone() {
        try {
            return (VacuumTxStateReplicaRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static VacuumTxStateReplicaRequestBuilder builder() {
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

    private static class Builder implements VacuumTxStateReplicaRequestBuilder {
        private Long enlistmentConsistencyToken;

        private ReplicationGroupIdMessage groupId;

        private Set<UUID> transactionIds;

        @Override
        public VacuumTxStateReplicaRequestBuilder enlistmentConsistencyToken(
                Long enlistmentConsistencyToken) {
            Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable");
            this.enlistmentConsistencyToken = enlistmentConsistencyToken;
            return this;
        }

        @Override
        public VacuumTxStateReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public VacuumTxStateReplicaRequestBuilder transactionIds(Set<UUID> transactionIds) {
            Objects.requireNonNull(transactionIds, "transactionIds is not marked @Nullable");
            this.transactionIds = transactionIds;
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
        public Set<UUID> transactionIds() {
            return transactionIds;
        }

        @Override
        public VacuumTxStateReplicaRequest build() {
            return new VacuumTxStateReplicaRequestImpl(Objects.requireNonNull(enlistmentConsistencyToken, "enlistmentConsistencyToken is not marked @Nullable"), Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(transactionIds, "transactionIds is not marked @Nullable"));
        }
    }
}
