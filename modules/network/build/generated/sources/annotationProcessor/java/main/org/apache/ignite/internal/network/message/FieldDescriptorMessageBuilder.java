package org.apache.ignite.internal.network.message;

import java.lang.String;

public interface FieldDescriptorMessageBuilder {
    FieldDescriptorMessageBuilder className(String className);

    String className();

    FieldDescriptorMessageBuilder flags(byte flags);

    byte flags();

    FieldDescriptorMessageBuilder name(String name);

    String name();

    FieldDescriptorMessageBuilder typeDescriptorId(int typeDescriptorId);

    int typeDescriptorId();

    FieldDescriptorMessage build();
}
