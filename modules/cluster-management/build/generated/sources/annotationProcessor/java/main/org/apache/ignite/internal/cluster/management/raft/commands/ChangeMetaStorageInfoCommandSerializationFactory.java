package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ChangeMetaStorageInfoCommandSerializationFactory implements MessageSerializationFactory<ChangeMetaStorageInfoCommand> {
    private final CmgMessagesFactory messageFactory;

    public ChangeMetaStorageInfoCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ChangeMetaStorageInfoCommand> createDeserializer() {
        return new ChangeMetaStorageInfoCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ChangeMetaStorageInfoCommand> createSerializer() {
        return ChangeMetaStorageInfoCommandSerializer.INSTANCE;
    }
}
