package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class RevisionConditionSerializationFactory implements MessageSerializationFactory<SimpleCondition.RevisionCondition> {
    private final MetaStorageMessagesFactory messageFactory;

    public RevisionConditionSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SimpleCondition.RevisionCondition> createDeserializer() {
        return new RevisionConditionDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SimpleCondition.RevisionCondition> createSerializer() {
        return RevisionConditionSerializer.INSTANCE;
    }
}
