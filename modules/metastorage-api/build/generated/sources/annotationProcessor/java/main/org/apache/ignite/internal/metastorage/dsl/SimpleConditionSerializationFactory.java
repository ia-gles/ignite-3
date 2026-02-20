package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class SimpleConditionSerializationFactory implements MessageSerializationFactory<SimpleCondition> {
    private final MetaStorageMessagesFactory messageFactory;

    public SimpleConditionSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SimpleCondition> createDeserializer() {
        return new SimpleConditionDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SimpleCondition> createSerializer() {
        return SimpleConditionSerializer.INSTANCE;
    }
}
