package org.apache.ignite.internal.cluster.management;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MetaStorageInfoSerializationFactory implements MessageSerializationFactory<MetaStorageInfo> {
    private final CmgMessagesFactory messageFactory;

    public MetaStorageInfoSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MetaStorageInfo> createDeserializer() {
        return new MetaStorageInfoDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MetaStorageInfo> createSerializer() {
        return MetaStorageInfoSerializer.INSTANCE;
    }
}
