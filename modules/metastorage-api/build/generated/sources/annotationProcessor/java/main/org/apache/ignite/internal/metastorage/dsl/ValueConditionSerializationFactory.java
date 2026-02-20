package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ValueConditionSerializationFactory implements MessageSerializationFactory<SimpleCondition.ValueCondition> {
    private final MetaStorageMessagesFactory messageFactory;

    public ValueConditionSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SimpleCondition.ValueCondition> createDeserializer() {
        return new ValueConditionDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SimpleCondition.ValueCondition> createSerializer() {
        return ValueConditionSerializer.INSTANCE;
    }
}
