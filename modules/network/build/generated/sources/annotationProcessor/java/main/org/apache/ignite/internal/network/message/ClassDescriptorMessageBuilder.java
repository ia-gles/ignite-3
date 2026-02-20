package org.apache.ignite.internal.network.message;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface ClassDescriptorMessageBuilder {
    ClassDescriptorMessageBuilder attributes(byte attributes);

    byte attributes();

    ClassDescriptorMessageBuilder className(String className);

    String className();

    ClassDescriptorMessageBuilder componentTypeDescriptorId(int componentTypeDescriptorId);

    int componentTypeDescriptorId();

    ClassDescriptorMessageBuilder componentTypeName(@Nullable String componentTypeName);

    @Nullable String componentTypeName();

    ClassDescriptorMessageBuilder descriptorId(int descriptorId);

    int descriptorId();

    ClassDescriptorMessageBuilder fields(Collection<FieldDescriptorMessage> fields);

    Collection<FieldDescriptorMessage> fields();

    ClassDescriptorMessageBuilder serializationFlags(byte serializationFlags);

    byte serializationFlags();

    ClassDescriptorMessageBuilder serializationType(byte serializationType);

    byte serializationType();

    ClassDescriptorMessageBuilder superClassDescriptorId(int superClassDescriptorId);

    int superClassDescriptorId();

    ClassDescriptorMessageBuilder superClassName(@Nullable String superClassName);

    @Nullable String superClassName();

    ClassDescriptorMessage build();
}
