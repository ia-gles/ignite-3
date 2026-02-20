package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StatementResultSerializationFactory implements MessageSerializationFactory<StatementResult> {
    private final MetaStorageMessagesFactory messageFactory;

    public StatementResultSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StatementResult> createDeserializer() {
        return new StatementResultDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StatementResult> createSerializer() {
        return StatementResultSerializer.INSTANCE;
    }
}
