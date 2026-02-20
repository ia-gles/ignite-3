package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReadMetaStorageInfoCommandSerializationFactory implements MessageSerializationFactory<ReadMetaStorageInfoCommand> {
    private final CmgMessagesFactory messageFactory;

    public ReadMetaStorageInfoCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadMetaStorageInfoCommand> createDeserializer() {
        return new ReadMetaStorageInfoCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadMetaStorageInfoCommand> createSerializer() {
        return ReadMetaStorageInfoCommandSerializer.INSTANCE;
    }
}
