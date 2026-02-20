package org.apache.ignite.internal.partition.replicator.network.command;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class FinishTxCommandV1Impl implements FinishTxCommandV1, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 40;

    @IgniteToStringInclude
    private final boolean commit;

    @IgniteToStringInclude
    private final HybridTimestamp commitTimestamp;

    @IgniteToStringInclude
    private final boolean full;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private final List<TablePartitionIdMessage> partitionIds;

    @IgniteToStringInclude
    private int requiredCatalogVersion;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    @IgniteToStringInclude
    private final UUID txId;

    private FinishTxCommandV1Impl(boolean commit, HybridTimestamp commitTimestamp, boolean full,
            HybridTimestamp initiatorTime, List<TablePartitionIdMessage> partitionIds,
            int requiredCatalogVersion, HybridTimestamp safeTime, UUID txId) {
        this.commit = commit;
        this.commitTimestamp = commitTimestamp;
        this.full = full;
        this.initiatorTime = initiatorTime;
        this.partitionIds = partitionIds;
        this.requiredCatalogVersion = requiredCatalogVersion;
        this.safeTime = safeTime;
        this.txId = txId;
    }

    @Override
    public boolean commit() {
        return commit;
    }

    @Override
    public HybridTimestamp commitTimestamp() {
        return commitTimestamp;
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
    public List<TablePartitionIdMessage> partitionIds() {
        return partitionIds;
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
    public UUID txId() {
        return txId;
    }

    @Override
    public MessageSerializer serializer() {
        return FinishTxCommandV1Serializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(FinishTxCommandV1Impl.class, this);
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
        var otherMessage = (FinishTxCommandV1Impl)other;
        return Objects.equals(this.commitTimestamp, otherMessage.commitTimestamp) && Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.partitionIds, otherMessage.partitionIds) && Objects.equals(this.safeTime, otherMessage.safeTime) && Objects.equals(this.txId, otherMessage.txId) && this.commit == otherMessage.commit && this.full == otherMessage.full && this.requiredCatalogVersion == otherMessage.requiredCatalogVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.commit, this.full, this.requiredCatalogVersion, this.commitTimestamp, this.initiatorTime, this.partitionIds, this.safeTime, this.txId);
        return result;
    }

    @Override
    public FinishTxCommandV1Impl clone() {
        try {
            return (FinishTxCommandV1Impl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static FinishTxCommandV1Builder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitionIds != null) {
            for (TablePartitionIdMessage obj : partitionIds) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitionIds != null) {
            for (TablePartitionIdMessage obj : partitionIds) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements FinishTxCommandV1Builder {
        private boolean commit;

        private HybridTimestamp commitTimestamp;

        private boolean full;

        private HybridTimestamp initiatorTime;

        private List<TablePartitionIdMessage> partitionIds;

        private int requiredCatalogVersion;

        private HybridTimestamp safeTime;

        private UUID txId;

        @Override
        public FinishTxCommandV1Builder commit(boolean commit) {
            this.commit = commit;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder commitTimestamp(HybridTimestamp commitTimestamp) {
            this.commitTimestamp = commitTimestamp;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder full(boolean full) {
            this.full = full;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder partitionIds(List<TablePartitionIdMessage> partitionIds) {
            Objects.requireNonNull(partitionIds, "partitionIds is not marked @Nullable");
            this.partitionIds = partitionIds;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder requiredCatalogVersion(int requiredCatalogVersion) {
            this.requiredCatalogVersion = requiredCatalogVersion;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public FinishTxCommandV1Builder txId(UUID txId) {
            Objects.requireNonNull(txId, "txId is not marked @Nullable");
            this.txId = txId;
            return this;
        }

        @Override
        public boolean commit() {
            return commit;
        }

        @Override
        public HybridTimestamp commitTimestamp() {
            return commitTimestamp;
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
        public List<TablePartitionIdMessage> partitionIds() {
            return partitionIds;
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
        public UUID txId() {
            return txId;
        }

        @Override
        public FinishTxCommandV1 build() {
            return new FinishTxCommandV1Impl(commit, commitTimestamp, full, Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), Objects.requireNonNull(partitionIds, "partitionIds is not marked @Nullable"), requiredCatalogVersion, safeTime, Objects.requireNonNull(txId, "txId is not marked @Nullable"));
        }
    }
}
