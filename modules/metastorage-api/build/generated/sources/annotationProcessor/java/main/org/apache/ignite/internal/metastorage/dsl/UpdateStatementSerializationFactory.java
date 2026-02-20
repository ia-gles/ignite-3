package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class UpdateStatementSerializationFactory implements MessageSerializationFactory<Statement.UpdateStatement> {
    private final MetaStorageMessagesFactory messageFactory;

    public UpdateStatementSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<Statement.UpdateStatement> createDeserializer() {
        return new UpdateStatementDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<Statement.UpdateStatement> createSerializer() {
        return UpdateStatementSerializer.INSTANCE;
    }
}
