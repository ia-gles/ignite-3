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

public class ClassDescriptorListMessageImpl implements ClassDescriptorListMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final Collection<ClassDescriptorMessage> messages;

    private ClassDescriptorListMessageImpl(Collection<ClassDescriptorMessage> messages) {
        this.messages = messages;
    }

    @Override
    public Collection<ClassDescriptorMessage> messages() {
        return messages;
    }

    @Override
    public MessageSerializer serializer() {
        return ClassDescriptorListMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ClassDescriptorListMessageImpl.class, this);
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
        var otherMessage = (ClassDescriptorListMessageImpl)other;
        return Objects.equals(this.messages, otherMessage.messages);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.messages);
        return result;
    }

    @Override
    public ClassDescriptorListMessageImpl clone() {
        try {
            return (ClassDescriptorListMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ClassDescriptorListMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messages != null) {
            for (ClassDescriptorMessage obj : messages) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (messages != null) {
            for (ClassDescriptorMessage obj : messages) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements ClassDescriptorListMessageBuilder {
        private Collection<ClassDescriptorMessage> messages;

        @Override
        public ClassDescriptorListMessageBuilder messages(
                Collection<ClassDescriptorMessage> messages) {
            Objects.requireNonNull(messages, "messages is not marked @Nullable");
            this.messages = messages;
            return this;
        }

        @Override
        public Collection<ClassDescriptorMessage> messages() {
            return messages;
        }

        @Override
        public ClassDescriptorListMessage build() {
            return new ClassDescriptorListMessageImpl(Objects.requireNonNull(messages, "messages is not marked @Nullable"));
        }
    }
}
