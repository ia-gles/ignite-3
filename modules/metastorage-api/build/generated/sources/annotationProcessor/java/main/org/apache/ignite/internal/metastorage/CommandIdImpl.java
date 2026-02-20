package org.apache.ignite.internal.metastorage;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CommandIdImpl implements CommandId, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 11;

    @IgniteToStringInclude
    private final long counter;

    @IgniteToStringInclude
    private final UUID nodeId;

    private CommandIdImpl(long counter, UUID nodeId) {
        this.counter = counter;
        this.nodeId = nodeId;
    }

    @Override
    public long counter() {
        return counter;
    }

    @Override
    public UUID nodeId() {
        return nodeId;
    }

    @Override
    public MessageSerializer serializer() {
        return CommandIdSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CommandIdImpl.class, this);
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
        var otherMessage = (CommandIdImpl)other;
        return Objects.equals(this.nodeId, otherMessage.nodeId) && this.counter == otherMessage.counter;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.counter, this.nodeId);
        return result;
    }

    @Override
    public CommandIdImpl clone() {
        try {
            return (CommandIdImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CommandIdBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CommandIdBuilder {
        private long counter;

        private UUID nodeId;

        @Override
        public CommandIdBuilder counter(long counter) {
            this.counter = counter;
            return this;
        }

        @Override
        public CommandIdBuilder nodeId(UUID nodeId) {
            Objects.requireNonNull(nodeId, "nodeId is not marked @Nullable");
            this.nodeId = nodeId;
            return this;
        }

        @Override
        public long counter() {
            return counter;
        }

        @Override
        public UUID nodeId() {
            return nodeId;
        }

        @Override
        public CommandId build() {
            return new CommandIdImpl(counter, Objects.requireNonNull(nodeId, "nodeId is not marked @Nullable"));
        }
    }
}
