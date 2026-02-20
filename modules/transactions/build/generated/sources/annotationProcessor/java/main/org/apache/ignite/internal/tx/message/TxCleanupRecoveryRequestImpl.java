package org.apache.ignite.internal.tx.message;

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

public class TxCleanupRecoveryRequestImpl implements TxCleanupRecoveryRequest, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 11;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage groupId;

    private TxCleanupRecoveryRequestImpl(ReplicationGroupIdMessage groupId) {
        this.groupId = groupId;
    }

    @Override
    public ReplicationGroupIdMessage groupId() {
        return groupId;
    }

    @Override
    public MessageSerializer serializer() {
        return TxCleanupRecoveryRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TxCleanupRecoveryRequestImpl.class, this);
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
        var otherMessage = (TxCleanupRecoveryRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId);
        return result;
    }

    @Override
    public TxCleanupRecoveryRequestImpl clone() {
        try {
            return (TxCleanupRecoveryRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TxCleanupRecoveryRequestBuilder builder() {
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

    private static class Builder implements TxCleanupRecoveryRequestBuilder {
        private ReplicationGroupIdMessage groupId;

        @Override
        public TxCleanupRecoveryRequestBuilder groupId(ReplicationGroupIdMessage groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReplicationGroupIdMessage groupId() {
            return groupId;
        }

        @Override
        public TxCleanupRecoveryRequest build() {
            return new TxCleanupRecoveryRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"));
        }
    }
}
