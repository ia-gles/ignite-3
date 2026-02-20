package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class StablePBMetaSerializationFactory implements MessageSerializationFactory<LocalStorageOutter.StablePBMeta> {
    private final RaftMessagesFactory messageFactory;

    public StablePBMetaSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalStorageOutter.StablePBMeta> createDeserializer() {
        return new StablePBMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalStorageOutter.StablePBMeta> createSerializer() {
        return StablePBMetaSerializer.INSTANCE;
    }
}
