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

public class ValueConditionImpl implements SimpleCondition.ValueCondition, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private final ByteBuffer key;

    @IgniteToStringInclude
    private final ConditionType type;

    @IgniteToStringInclude
    private final ByteBuffer value;

    private ValueConditionImpl(ByteBuffer key, ConditionType type, ByteBuffer value) {
        this.key = key;
        this.type = type;
        this.value = value;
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
    public ByteBuffer value() {
        return value;
    }

    @Override
    public MessageSerializer serializer() {
        return ValueConditionSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ValueConditionImpl.class, this);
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
        var otherMessage = (ValueConditionImpl)other;
        return Objects.equals(this.key, otherMessage.key) && Objects.equals(this.type, otherMessage.type) && Objects.equals(this.value, otherMessage.value);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.key, this.type, this.value);
        return result;
    }

    @Override
    public ValueConditionImpl clone() {
        try {
            return (ValueConditionImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ValueConditionBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ValueConditionBuilder {
        private ByteBuffer key;

        private ConditionType type;

        private ByteBuffer value;

        @Override
        public ValueConditionBuilder key(ByteBuffer key) {
            Objects.requireNonNull(key, "key is not marked @Nullable");
            this.key = key;
            return this;
        }

        @Override
        public ValueConditionBuilder type(ConditionType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public ValueConditionBuilder value(ByteBuffer value) {
            Objects.requireNonNull(value, "value is not marked @Nullable");
            this.value = value;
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
        public ByteBuffer value() {
            return value;
        }

        @Override
        public SimpleCondition.ValueCondition build() {
            return new ValueConditionImpl(Objects.requireNonNull(key, "key is not marked @Nullable"), Objects.requireNonNull(type, "type is not marked @Nullable"), Objects.requireNonNull(value, "value is not marked @Nullable"));
        }
    }
}
