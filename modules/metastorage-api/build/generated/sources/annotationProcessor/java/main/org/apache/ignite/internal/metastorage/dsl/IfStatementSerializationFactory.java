package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class IfStatementSerializationFactory implements MessageSerializationFactory<Statement.IfStatement> {
    private final MetaStorageMessagesFactory messageFactory;

    public IfStatementSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<Statement.IfStatement> createDeserializer() {
        return new IfStatementDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<Statement.IfStatement> createSerializer() {
        return IfStatementSerializer.INSTANCE;
    }
}
