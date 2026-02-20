package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteStringifier;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.internal.tostring.SizeOnlyStringifier;

public class RemoveAllCommandImpl implements RemoveAllCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 51;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteStringifier(
            name = "keys.size",
            value = SizeOnlyStringifier.class
    )
    private final List<ByteBuffer> keys;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    private RemoveAllCommandImpl(HybridTimestamp initiatorTime, List<ByteBuffer> keys,
            HybridTimestamp safeTime) {
        this.initiatorTime = initiatorTime;
        this.keys = keys;
        this.safeTime = safeTime;
    }

    @Override
    public HybridTimestamp initiatorTime() {
        return initiatorTime;
    }

    @Override
    public List<ByteBuffer> keys() {
        return keys;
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
        return RemoveAllCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RemoveAllCommandImpl.class, this);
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
        var otherMessage = (RemoveAllCommandImpl)other;
        return Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.keys, otherMessage.keys) && Objects.equals(this.safeTime, otherMessage.safeTime);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.initiatorTime, this.keys, this.safeTime);
        return result;
    }

    @Override
    public RemoveAllCommandImpl clone() {
        try {
            return (RemoveAllCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RemoveAllCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RemoveAllCommandBuilder {
        private HybridTimestamp initiatorTime;

        private List<ByteBuffer> keys;

        private HybridTimestamp safeTime;

        @Override
        public RemoveAllCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public RemoveAllCommandBuilder keys(List<ByteBuffer> keys) {
            Objects.requireNonNull(keys, "keys is not marked @Nullable");
            this.keys = keys;
            return this;
        }

        @Override
        public RemoveAllCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public HybridTimestamp initiatorTime() {
            return initiatorTime;
        }

        @Override
        public List<ByteBuffer> keys() {
            return keys;
        }

        @Override
        public HybridTimestamp safeTime() {
            return safeTime;
        }

        @Override
        public RemoveAllCommand build() {
            return new RemoveAllCommandImpl(Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), Objects.requireNonNull(keys, "keys is not marked @Nullable"), safeTime);
        }
    }
}
