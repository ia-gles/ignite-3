package org.apache.ignite.internal.network.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ClassDescriptorMessageImpl implements ClassDescriptorMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 8;

    @IgniteToStringInclude
    private final byte attributes;

    @IgniteToStringInclude
    private final String className;

    @IgniteToStringInclude
    private final int componentTypeDescriptorId;

    @IgniteToStringInclude
    private final String componentTypeName;

    @IgniteToStringInclude
    private final int descriptorId;

    @IgniteToStringInclude
    private final Collection<FieldDescriptorMessage> fields;

    @IgniteToStringInclude
    private final byte serializationFlags;

    @IgniteToStringInclude
    private final byte serializationType;

    @IgniteToStringInclude
    private final int superClassDescriptorId;

    @IgniteToStringInclude
    private final String superClassName;

    private ClassDescriptorMessageImpl(byte attributes, String className,
            int componentTypeDescriptorId, String componentTypeName, int descriptorId,
            Collection<FieldDescriptorMessage> fields, byte serializationFlags,
            byte serializationType, int superClassDescriptorId, String superClassName) {
        this.attributes = attributes;
        this.className = className;
        this.componentTypeDescriptorId = componentTypeDescriptorId;
        this.componentTypeName = componentTypeName;
        this.descriptorId = descriptorId;
        this.fields = fields;
        this.serializationFlags = serializationFlags;
        this.serializationType = serializationType;
        this.superClassDescriptorId = superClassDescriptorId;
        this.superClassName = superClassName;
    }

    @Override
    public byte attributes() {
        return attributes;
    }

    @Override
    public String className() {
        return className;
    }

    @Override
    public int componentTypeDescriptorId() {
        return componentTypeDescriptorId;
    }

    @Override
    public String componentTypeName() {
        return componentTypeName;
    }

    @Override
    public int descriptorId() {
        return descriptorId;
    }

    @Override
    public Collection<FieldDescriptorMessage> fields() {
        return fields;
    }

    @Override
    public byte serializationFlags() {
        return serializationFlags;
    }

    @Override
    public byte serializationType() {
        return serializationType;
    }

    @Override
    public int superClassDescriptorId() {
        return superClassDescriptorId;
    }

    @Override
    public String superClassName() {
        return superClassName;
    }

    @Override
    public MessageSerializer serializer() {
        return ClassDescriptorMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ClassDescriptorMessageImpl.class, this);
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
        var otherMessage = (ClassDescriptorMessageImpl)other;
        return Objects.equals(this.className, otherMessage.className) && Objects.equals(this.componentTypeName, otherMessage.componentTypeName) && Objects.equals(this.fields, otherMessage.fields) && Objects.equals(this.superClassName, otherMessage.superClassName) && this.attributes == otherMessage.attributes && this.componentTypeDescriptorId == otherMessage.componentTypeDescriptorId && this.descriptorId == otherMessage.descriptorId && this.serializationFlags == otherMessage.serializationFlags && this.serializationType == otherMessage.serializationType && this.superClassDescriptorId == otherMessage.superClassDescriptorId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.attributes, this.componentTypeDescriptorId, this.descriptorId, this.serializationFlags, this.serializationType, this.superClassDescriptorId, this.className, this.componentTypeName, this.fields, this.superClassName);
        return result;
    }

    @Override
    public ClassDescriptorMessageImpl clone() {
        try {
            return (ClassDescriptorMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ClassDescriptorMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (fields != null) {
            for (FieldDescriptorMessage obj : fields) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (fields != null) {
            for (FieldDescriptorMessage obj : fields) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements ClassDescriptorMessageBuilder {
        private byte attributes;

        private String className;

        private int componentTypeDescriptorId;

        private String componentTypeName;

        private int descriptorId;

        private Collection<FieldDescriptorMessage> fields;

        private byte serializationFlags;

        private byte serializationType;

        private int superClassDescriptorId;

        private String superClassName;

        @Override
        public ClassDescriptorMessageBuilder attributes(byte attributes) {
            this.attributes = attributes;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder className(String className) {
            Objects.requireNonNull(className, "className is not marked @Nullable");
            this.className = className;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder componentTypeDescriptorId(
                int componentTypeDescriptorId) {
            this.componentTypeDescriptorId = componentTypeDescriptorId;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder componentTypeName(String componentTypeName) {
            this.componentTypeName = componentTypeName;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder descriptorId(int descriptorId) {
            this.descriptorId = descriptorId;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder fields(Collection<FieldDescriptorMessage> fields) {
            Objects.requireNonNull(fields, "fields is not marked @Nullable");
            this.fields = fields;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder serializationFlags(byte serializationFlags) {
            this.serializationFlags = serializationFlags;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder serializationType(byte serializationType) {
            this.serializationType = serializationType;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder superClassDescriptorId(int superClassDescriptorId) {
            this.superClassDescriptorId = superClassDescriptorId;
            return this;
        }

        @Override
        public ClassDescriptorMessageBuilder superClassName(String superClassName) {
            this.superClassName = superClassName;
            return this;
        }

        @Override
        public byte attributes() {
            return attributes;
        }

        @Override
        public String className() {
            return className;
        }

        @Override
        public int componentTypeDescriptorId() {
            return componentTypeDescriptorId;
        }

        @Override
        public String componentTypeName() {
            return componentTypeName;
        }

        @Override
        public int descriptorId() {
            return descriptorId;
        }

        @Override
        public Collection<FieldDescriptorMessage> fields() {
            return fields;
        }

        @Override
        public byte serializationFlags() {
            return serializationFlags;
        }

        @Override
        public byte serializationType() {
            return serializationType;
        }

        @Override
        public int superClassDescriptorId() {
            return superClassDescriptorId;
        }

        @Override
        public String superClassName() {
            return superClassName;
        }

        @Override
        public ClassDescriptorMessage build() {
            return new ClassDescriptorMessageImpl(attributes, Objects.requireNonNull(className, "className is not marked @Nullable"), componentTypeDescriptorId, componentTypeName, descriptorId, Objects.requireNonNull(fields, "fields is not marked @Nullable"), serializationFlags, serializationType, superClassDescriptorId, superClassName);
        }
    }
}
