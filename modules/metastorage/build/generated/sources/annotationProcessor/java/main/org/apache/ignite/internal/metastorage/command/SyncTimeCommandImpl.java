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

public class SyncTimeCommandImpl implements SyncTimeCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 70;

    @IgniteToStringInclude
    private final long initiatorTerm;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    private SyncTimeCommandImpl(long initiatorTerm, HybridTimestamp initiatorTime,
            HybridTimestamp safeTime) {
        this.initiatorTerm = initiatorTerm;
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
    }

    @Override
    public long initiatorTerm() {
        return initiatorTerm;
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
        return SyncTimeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SyncTimeCommandImpl.class, this);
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
        var otherMessage = (SyncTimeCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime) && this.initiatorTerm == otherMessage.initiatorTerm;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.initiatorTerm, this.initiatorTime, this.safeTime);
        return result;
    }

    @Override
    public SyncTimeCommandImpl clone() {
        try {
            return (SyncTimeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SyncTimeCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SyncTimeCommandBuilder {
        private long initiatorTerm;

        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        @Override
        public SyncTimeCommandBuilder initiatorTerm(long initiatorTerm) {
            this.initiatorTerm = initiatorTerm;
            return this;
        }

        @Override
        public SyncTimeCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public SyncTimeCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public long initiatorTerm() {
            return initiatorTerm;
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
        public SyncTimeCommand build() {
            return new SyncTimeCommandImpl(initiatorTerm, Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime);
        }
    }
}
