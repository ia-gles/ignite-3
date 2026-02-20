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

public class OperationImpl implements Operation, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final ByteBuffer key;

    @IgniteToStringInclude
    private final OperationType type;

    @IgniteToStringInclude
    private final ByteBuffer value;

    private OperationImpl(ByteBuffer key, OperationType type, ByteBuffer value) {
        this.key = key;
        this.type = type;
        this.value = value;
    }

    @Override
    public ByteBuffer key() {
        return key;
    }

    @Override
    public OperationType type() {
        return type;
    }

    @Override
    public ByteBuffer value() {
        return value;
    }

    @Override
    public MessageSerializer serializer() {
        return OperationSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(OperationImpl.class, this);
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
        var otherMessage = (OperationImpl)other;
        return Objects.equals(this.key, otherMessage.key) && Objects.equals(this.type, otherMessage.type) && Objects.equals(this.value, otherMessage.value);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.key, this.type, this.value);
        return result;
    }

    @Override
    public OperationImpl clone() {
        try {
            return (OperationImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static OperationBuilder builder() {
        return new Builder();
    }

    private static class Builder implements OperationBuilder {
        private ByteBuffer key;

        private OperationType type;

        private ByteBuffer value;

        @Override
        public OperationBuilder key(ByteBuffer key) {
            this.key = key;
            return this;
        }

        @Override
        public OperationBuilder type(OperationType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public OperationBuilder value(ByteBuffer value) {
            this.value = value;
            return this;
        }

        @Override
        public ByteBuffer key() {
            return key;
        }

        @Override
        public OperationType type() {
            return type;
        }

        @Override
        public ByteBuffer value() {
            return value;
        }

        @Override
        public Operation build() {
            return new OperationImpl(key, Objects.requireNonNull(type, "type is not marked @Nullable"), value);
        }
    }
}
