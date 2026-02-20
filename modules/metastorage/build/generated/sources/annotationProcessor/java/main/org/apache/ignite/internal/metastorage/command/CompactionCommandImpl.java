package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CompactionCommandImpl implements CompactionCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 72;

    @IgniteToStringInclude
    private final long compactionRevision;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    private CompactionCommandImpl(long compactionRevision, HybridTimestamp initiatorTime,
            HybridTimestamp safeTime) {
        this.compactionRevision = compactionRevision;
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
    }

    @Override
    public long compactionRevision() {
        return compactionRevision;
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
    public MessageSerializer serializer() {
        return CompactionCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CompactionCommandImpl.class, this);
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
        var otherMessage = (CompactionCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime) && this.compactionRevision == otherMessage.compactionRevision;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.compactionRevision, this.initiatorTime, this.safeTime);
        return result;
    }

    @Override
    public CompactionCommandImpl clone() {
        try {
            return (CompactionCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CompactionCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CompactionCommandBuilder {
        private long compactionRevision;

        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        @Override
        public CompactionCommandBuilder compactionRevision(long compactionRevision) {
            this.compactionRevision = compactionRevision;
            return this;
        }

        @Override
        public CompactionCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public CompactionCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public long compactionRevision() {
            return compactionRevision;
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
        public CompactionCommand build() {
            return new CompactionCommandImpl(compactionRevision, Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime);
        }
    }
}
