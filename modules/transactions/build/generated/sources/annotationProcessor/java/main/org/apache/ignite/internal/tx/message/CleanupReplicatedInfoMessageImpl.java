package org.apache.ignite.internal.tx.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CleanupReplicatedInfoMessageImpl implements CleanupReplicatedInfoMessage, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 18;

    @IgniteToStringInclude
    private final List<ReplicationGroupIdMessage> partitions;

    @IgniteToStringInclude
    private final UUID txId;

    private CleanupReplicatedInfoMessageImpl(List<ReplicationGroupIdMessage> partitions,
            UUID txId) {
        this.partitions = partitions;
        this.txId = txId;
    }

    @Override
    public List<ReplicationGroupIdMessage> partitions() {
        return partitions;
    }

    @Override
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return CleanupReplicatedInfoMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CleanupReplicatedInfoMessageImpl.class, this);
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
        var otherMessage = (CleanupReplicatedInfoMessageImpl)other;
        return Objects.equals(this.partitions, otherMessage.partitions) && Objects.equals(this.txId, otherMessage.txId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.partitions, this.txId);
        return result;
    }

    @Override
    public CleanupReplicatedInfoMessageImpl clone() {
        try {
            return (CleanupReplicatedInfoMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CleanupReplicatedInfoMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitions != null) {
            for (ReplicationGroupIdMessage obj : partitions) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitions != null) {
            for (ReplicationGroupIdMessage obj : partitions) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements CleanupReplicatedInfoMessageBuilder {
        private List<ReplicationGroupIdMessage> partitions;

        private UUID txId;

        @Override
        public CleanupReplicatedInfoMessageBuilder partitions(
                List<ReplicationGroupIdMessage> partitions) {
            Objects.requireNonNull(partitions, "partitions is not marked @Nullable");
            this.partitions = partitions;
            return this;
        }

        @Override
        public CleanupReplicatedInfoMessageBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public List<ReplicationGroupIdMessage> partitions() {
            return partitions;
        }

        @Override
        public UUID txId() {
            return txId;
        }

        @Override
        public CleanupReplicatedInfoMessage build() {
            return new CleanupReplicatedInfoMessageImpl(Objects.requireNonNull(partitions, "partitions is not marked @Nullable"), Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
