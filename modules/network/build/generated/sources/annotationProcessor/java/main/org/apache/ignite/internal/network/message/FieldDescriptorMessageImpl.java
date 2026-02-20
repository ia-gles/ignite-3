package org.apache.ignite.internal.network.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class FieldDescriptorMessageImpl implements FieldDescriptorMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 9;

    @IgniteToStringInclude
    private final String className;

    @IgniteToStringInclude
    private final byte flags;

    @IgniteToStringInclude
    private final String name;

    @IgniteToStringInclude
    private final int typeDescriptorId;

    private FieldDescriptorMessageImpl(String className, byte flags, String name,
            int typeDescriptorId) {
        this.className = className;
        this.flags = flags;
        this.name = name;
        this.typeDescriptorId = typeDescriptorId;
    }

    @Override
    public String className() {
        return className;
    }

    @Override
    public byte flags() {
        return flags;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int typeDescriptorId() {
        return typeDescriptorId;
    }

    @Override
    public MessageSerializer serializer() {
        return FieldDescriptorMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(FieldDescriptorMessageImpl.class, this);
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
        var otherMessage = (FieldDescriptorMessageImpl)other;
        return Objects.equals(this.className, otherMessage.className) && Objects.equals(this.name, otherMessage.name) && this.flags == otherMessage.flags && this.typeDescriptorId == otherMessage.typeDescriptorId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.flags, this.typeDescriptorId, this.className, this.name);
        return result;
    }

    @Override
    public FieldDescriptorMessageImpl clone() {
        try {
            return (FieldDescriptorMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static FieldDescriptorMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements FieldDescriptorMessageBuilder {
        private String className;

        private byte flags;

        private String name;

        private int typeDescriptorId;

        @Override
        public FieldDescriptorMessageBuilder className(String className) {
            Objects.requireNonNull(className, "className is not marked @Nullable");
            this.className = className;
            return this;
        }

        @Override
        public FieldDescriptorMessageBuilder flags(byte flags) {
            this.flags = flags;
            return this;
        }

        @Override
        public FieldDescriptorMessageBuilder name(String name) {
            Objects.requireNonNull(name, "name is not marked @Nullable");
            this.name = name;
            return this;
        }

        @Override
        public FieldDescriptorMessageBuilder typeDescriptorId(int typeDescriptorId) {
            this.typeDescriptorId = typeDescriptorId;
            return this;
        }

        @Override
        public String className() {
            return className;
        }

        @Override
        public byte flags() {
            return flags;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public int typeDescriptorId() {
            return typeDescriptorId;
        }

        @Override
        public FieldDescriptorMessage build() {
            return new FieldDescriptorMessageImpl(Objects.requireNonNull(className, "className is not marked @Nullable"), flags, Objects.requireNonNull(name, "name is not marked @Nullable"), typeDescriptorId);
        }
    }
}
