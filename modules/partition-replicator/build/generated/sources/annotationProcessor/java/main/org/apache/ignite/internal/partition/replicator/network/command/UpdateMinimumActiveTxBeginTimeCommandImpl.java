package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class UpdateMinimumActiveTxBeginTimeCommandImpl implements UpdateMinimumActiveTxBeginTimeCommand, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 45;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    @IgniteToStringInclude
    private final long timestamp;

    private UpdateMinimumActiveTxBeginTimeCommandImpl(HybridTimestamp initiatorTime,
            HybridTimestamp safeTime, long timestamp) {
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
        this.timestamp = timestamp;
    }

    @Override
    public HybridTimestamp initiatorTime() {
        return initiatorTime;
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
    public long timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return UpdateMinimumActiveTxBeginTimeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(UpdateMinimumActiveTxBeginTimeCommandImpl.class, this);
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
        var otherMessage = (UpdateMinimumActiveTxBeginTimeCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime) && this.timestamp == otherMessage.timestamp;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.timestamp, this.initiatorTime, this.safeTime);
        return result;
    }

    @Override
    public UpdateMinimumActiveTxBeginTimeCommandImpl clone() {
        try {
            return (UpdateMinimumActiveTxBeginTimeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static UpdateMinimumActiveTxBeginTimeCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements UpdateMinimumActiveTxBeginTimeCommandBuilder {
        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        private long timestamp;

        @Override
        public UpdateMinimumActiveTxBeginTimeCommandBuilder initiatorTime(
                HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public UpdateMinimumActiveTxBeginTimeCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public UpdateMinimumActiveTxBeginTimeCommandBuilder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public HybridTimestamp initiatorTime() {
            return initiatorTime;
        }

        @Override
        public HybridTimestamp safeTime() {
            return safeTime;
        }

        @Override
        public long timestamp() {
            return timestamp;
        }

        @Override
        public UpdateMinimumActiveTxBeginTimeCommand build() {
            return new UpdateMinimumActiveTxBeginTimeCommandImpl(Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime, timestamp);
        }
    }
}
