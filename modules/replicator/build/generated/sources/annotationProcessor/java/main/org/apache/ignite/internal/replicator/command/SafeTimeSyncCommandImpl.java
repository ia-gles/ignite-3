package org.apache.ignite.internal.replicator.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SafeTimeSyncCommandImpl implements SafeTimeSyncCommand, Cloneable {
    public static final short GROUP_TYPE = 8;

    public static final short TYPE = 40;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    private SafeTimeSyncCommandImpl(HybridTimestamp initiatorTime, HybridTimestamp safeTime) {
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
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
        return SafeTimeSyncCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SafeTimeSyncCommandImpl.class, this);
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
        var otherMessage = (SafeTimeSyncCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.initiatorTime, this.safeTime);
        return result;
    }

    @Override
    public SafeTimeSyncCommandImpl clone() {
        try {
            return (SafeTimeSyncCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SafeTimeSyncCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SafeTimeSyncCommandBuilder {
        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        @Override
        public SafeTimeSyncCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public SafeTimeSyncCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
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
        public SafeTimeSyncCommand build() {
            return new SafeTimeSyncCommandImpl(Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime);
        }
    }
}
