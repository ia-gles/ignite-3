package org.apache.ignite.internal.partition.replicator.network.command;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class UpdateAllCommandImpl implements UpdateAllCommand, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 42;

    @IgniteToStringInclude
    private final boolean full;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private final Long leaseStartTime;

    @IgniteToStringInclude
    private final Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate;

    @IgniteToStringInclude
    private int requiredCatalogVersion;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    @IgniteToStringInclude
    private final ReplicationGroupIdMessage commitPartitionId;

    @IgniteToStringInclude
    private final UUID txCoordinatorId;

    @IgniteToStringInclude
    private final UUID txId;

    private UpdateAllCommandImpl(boolean full, HybridTimestamp initiatorTime, Long leaseStartTime,
            Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate, int requiredCatalogVersion,
            HybridTimestamp safeTime, ReplicationGroupIdMessage commitPartitionId,
            UUID txCoordinatorId, UUID txId) {
        this.full = full;
        this.initiatorTime = initiatorTime;
        this.leaseStartTime = leaseStartTime;
        this.messageRowsToUpdate = messageRowsToUpdate;
        this.requiredCatalogVersion = requiredCatalogVersion;
        this.safeTime = safeTime;
        this.commitPartitionId = commitPartitionId;
        this.txCoordinatorId = txCoordinatorId;
        this.txId = txId;
    }

    @Override
    public boolean full() {
        return full;
    }

    @Override
    public HybridTimestamp initiatorTime() {
        return initiatorTime;
    }

    @Override
    public Long leaseStartTime() {
        return leaseStartTime;
    }

    @Override
    public Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate() {
        return messageRowsToUpdate;
    }

    @Override
    public void requiredCatalogVersion(int requiredCatalogVersion) {
        this.requiredCatalogVersion = requiredCatalogVersion;
    }

    @Override
    public int requiredCatalogVersion() {
        return requiredCatalogVersion;
    }

    @Override
    public void safeTime(HybridTimestamp safeTime) {
        this.safeTime = safeTime;
    }

    @Override
    public HybridTimestamp safeTime() {
        return safeTime;
    }

    @Override
    public ReplicationGroupIdMessage commitPartitionId() {
        return commitPartitionId;
    }

    @Override
    public UUID txCoordinatorId() {
        return txCoordinatorId;
    }

    @Override
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return UpdateAllCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(UpdateAllCommandImpl.class, this);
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
        var otherMessage = (UpdateAllCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.leaseStartTime, otherMessage.leaseStartTime) && Objects.equals(this.messageRowsToUpdate, otherMessage.messageRowsToUpdate) && Objects.equals(this.safeTime, otherMessage.safeTime) && Objects.equals(this.commitPartitionId, otherMessage.commitPartitionId) && Objects.equals(this.txCoordinatorId, otherMessage.txCoordinatorId) && Objects.equals(this.txId, otherMessage.txId) && this.full == otherMessage.full && this.requiredCatalogVersion == otherMessage.requiredCatalogVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.full, this.requiredCatalogVersion, this.initiatorTime, this.leaseStartTime, this.messageRowsToUpdate, this.safeTime, this.commitPartitionId, this.txCoordinatorId, this.txId);
        return result;
    }

    @Override
    public UpdateAllCommandImpl clone() {
        try {
            return (UpdateAllCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static UpdateAllCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messageRowsToUpdate != null) {
            Set<Map.Entry<UUID, TimedBinaryRowMessage>> messageRowsToUpdateEntrySet = messageRowsToUpdate.entrySet();
            for (Map.Entry<UUID, TimedBinaryRowMessage> entry : messageRowsToUpdateEntrySet) {
                UUID key = entry.getKey();
                TimedBinaryRowMessage value = entry.getValue();
                if (value != null) value.prepareMarshal(usedDescriptors, marshaller);
            }
        }

        if (commitPartitionId != null) commitPartitionId.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messageRowsToUpdate != null) {
            Set<Map.Entry<UUID, TimedBinaryRowMessage>> messageRowsToUpdateEntrySet = messageRowsToUpdate.entrySet();
            for (Map.Entry<UUID, TimedBinaryRowMessage> entry : messageRowsToUpdateEntrySet) {
                UUID key = entry.getKey();
                TimedBinaryRowMessage value = entry.getValue();
                if (value != null) value.unmarshal(marshaller, descriptorsObj);
            }
        }

        if (commitPartitionId != null) commitPartitionId.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements UpdateAllCommandBuilder {
        private boolean full;

        private HybridTimestamp initiatorTime;

        private Long leaseStartTime;

        private Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate;

        private int requiredCatalogVersion;

        private HybridTimestamp safeTime;

        private ReplicationGroupIdMessage commitPartitionId;

        private UUID txCoordinatorId;

        private UUID txId;

        @Override
        public UpdateAllCommandBuilder full(boolean full) {
            this.full = full;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder leaseStartTime(Long leaseStartTime) {
            this.leaseStartTime = leaseStartTime;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder messageRowsToUpdate(
                Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate) {
            Objects.requireNonNull(messageRowsToUpdate, "messageRowsToUpdate is not marked @Nullable");
            this.messageRowsToUpdate = messageRowsToUpdate;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder requiredCatalogVersion(int requiredCatalogVersion) {
            this.requiredCatalogVersion = requiredCatalogVersion;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder commitPartitionId(
                ReplicationGroupIdMessage commitPartitionId) {
            Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable");
            this.commitPartitionId = commitPartitionId;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder txCoordinatorId(UUID txCoordinatorId) {
            Objects.requireNonNull(txCoordinatorId, "txCoordinatorId is not marked @Nullable");
            this.txCoordinatorId = txCoordinatorId;
            return this;
        }

        @Override
        public UpdateAllCommandBuilder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public boolean full() {
            return full;
        }

        @Override
        public HybridTimestamp initiatorTime() {
            return initiatorTime;
        }

        @Override
        public Long leaseStartTime() {
            return leaseStartTime;
        }

        @Override
        public Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate() {
            return messageRowsToUpdate;
        }

        @Override
        public int requiredCatalogVersion() {
            return requiredCatalogVersion;
        }

        @Override
        public HybridTimestamp safeTime() {
            return safeTime;
        }

        @Override
        public ReplicationGroupIdMessage commitPartitionId() {
            return commitPartitionId;
        }

        @Override
        public UUID txCoordinatorId() {
            return txCoordinatorId;
        }

        @Override
        public UUID txId() {
            return txId;
        }

        @Override
        public UpdateAllCommand build() {
            return new UpdateAllCommandImpl(full, Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), leaseStartTime, Objects.requireNonNull(messageRowsToUpdate, "messageRowsToUpdate is not marked @Nullable"), requiredCatalogVersion, safeTime, Objects.requireNonNull(commitPartitionId, "commitPartitionId is not marked @Nullable"), Objects.requireNonNull(txCoordinatorId, "txCoordinatorId is not marked @Nullable"), Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
