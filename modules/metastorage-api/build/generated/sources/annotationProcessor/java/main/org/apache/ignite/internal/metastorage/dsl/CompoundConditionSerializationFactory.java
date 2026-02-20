package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CompoundConditionSerializationFactory implements MessageSerializationFactory<CompoundCondition> {
    private final MetaStorageMessagesFactory messageFactory;

    public CompoundConditionSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CompoundCondition> createDeserializer() {
        return new CompoundConditionDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CompoundCondition> createSerializer() {
        return CompoundConditionSerializer.INSTANCE;
    }
}
