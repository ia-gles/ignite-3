package org.apache.ignite.internal.network.message;

import java.util.Collection;

public interface ClassDescriptorListMessageBuilder {
    ClassDescriptorListMessageBuilder messages(Collection<ClassDescriptorMessage> messages);

    Collection<ClassDescriptorMessage> messages();

    ClassDescriptorListMessage build();
}
