package org.apache.ignite.internal.replicator.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class PrimaryReplicaChangeCommandImpl implements PrimaryReplicaChangeCommand, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 41;

    @IgniteToStringInclude
    private final long leaseStartTime;

    @IgniteToStringInclude
    private final UUID primaryReplicaNodeId;

    @IgniteToStringInclude
    private final String primaryReplicaNodeName;

    private PrimaryReplicaChangeCommandImpl(long leaseStartTime, UUID primaryReplicaNodeId,
            String primaryReplicaNodeName) {
        this.leaseStartTime = leaseStartTime;
        this.primaryReplicaNodeId = primaryReplicaNodeId;
        this.primaryReplicaNodeName = primaryReplicaNodeName;
    }

    @Override
    public long leaseStartTime() {
        return leaseStartTime;
    }

    @Override
    public UUID primaryReplicaNodeId() {
        return primaryReplicaNodeId;
    }

    @Override
    public String primaryReplicaNodeName() {
        return primaryReplicaNodeName;
    }

    @Override
    public MessageSerializer serializer() {
        return PrimaryReplicaChangeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(PrimaryReplicaChangeCommandImpl.class, this);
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
        var otherMessage = (PrimaryReplicaChangeCommandImpl)other;
        return Objects.equals(this.primaryReplicaNodeId, otherMessage.primaryReplicaNodeId) && Objects.equals(this.primaryReplicaNodeName, otherMessage.primaryReplicaNodeName) && this.leaseStartTime == otherMessage.leaseStartTime;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.leaseStartTime, this.primaryReplicaNodeId, this.primaryReplicaNodeName);
        return result;
    }

    @Override
    public PrimaryReplicaChangeCommandImpl clone() {
        try {
            return (PrimaryReplicaChangeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static PrimaryReplicaChangeCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements PrimaryReplicaChangeCommandBuilder {
        private long leaseStartTime;

        private UUID primaryReplicaNodeId;

        private String primaryReplicaNodeName;

        @Override
        public PrimaryReplicaChangeCommandBuilder leaseStartTime(long leaseStartTime) {
            this.leaseStartTime = leaseStartTime;
            return this;
        }

        @Override
        public PrimaryReplicaChangeCommandBuilder primaryReplicaNodeId(UUID primaryReplicaNodeId) {
            Objects.requireNonNull(primaryReplicaNodeId, "primaryReplicaNodeId is not marked @Nullable");
            this.primaryReplicaNodeId = primaryReplicaNodeId;
            return this;
        }

        @Override
        public PrimaryReplicaChangeCommandBuilder primaryReplicaNodeName(
                String primaryReplicaNodeName) {
            Objects.requireNonNull(primaryReplicaNodeName, "primaryReplicaNodeName is not marked @Nullable");
            this.primaryReplicaNodeName = primaryReplicaNodeName;
            return this;
        }

        @Override
        public long leaseStartTime() {
            return leaseStartTime;
        }

        @Override
        public UUID primaryReplicaNodeId() {
            return primaryReplicaNodeId;
        }

        @Override
        public String primaryReplicaNodeName() {
            return primaryReplicaNodeName;
        }

        @Override
        public PrimaryReplicaChangeCommand build() {
            return new PrimaryReplicaChangeCommandImpl(leaseStartTime, Objects.requireNonNull(primaryReplicaNodeId, "primaryReplicaNodeId is not marked @Nullable"), Objects.requireNonNull(primaryReplicaNodeName, "primaryReplicaNodeName is not marked @Nullable"));
        }
    }
}
