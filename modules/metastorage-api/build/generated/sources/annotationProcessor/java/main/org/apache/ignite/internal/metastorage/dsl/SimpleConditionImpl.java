package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class SimpleConditionImpl implements SimpleCondition, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final ByteBuffer key;

    @IgniteToStringInclude
    private final ConditionType type;

    private SimpleConditionImpl(ByteBuffer key, ConditionType type) {
        this.key = key;
        this.type = type;
    }

    @Override
    public ByteBuffer key() {
        return key;
    }

    @Override
    public ConditionType type() {
        return type;
    }

    @Override
    public MessageSerializer serializer() {
        return SimpleConditionSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SimpleConditionImpl.class, this);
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
        var otherMessage = (SimpleConditionImpl)other;
        return Objects.equals(this.key, otherMessage.key) && Objects.equals(this.type, otherMessage.type);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.key, this.type);
        return result;
    }

    @Override
    public SimpleConditionImpl clone() {
        try {
            return (SimpleConditionImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SimpleConditionBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SimpleConditionBuilder {
        private ByteBuffer key;

        private ConditionType type;

        @Override
        public SimpleConditionBuilder key(ByteBuffer key) {
            Objects.requireNonNull(key, "key is not marked @Nullable");
            this.key = key;
            return this;
        }

        @Override
        public SimpleConditionBuilder type(ConditionType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public ByteBuffer key() {
            return key;
        }

        @Override
        public ConditionType type() {
            return type;
        }

        @Override
        public SimpleCondition build() {
            return new SimpleConditionImpl(Objects.requireNonNull(key, "key is not marked @Nullable"), Objects.requireNonNull(type, "type is not marked @Nullable"));
        }
    }
}
