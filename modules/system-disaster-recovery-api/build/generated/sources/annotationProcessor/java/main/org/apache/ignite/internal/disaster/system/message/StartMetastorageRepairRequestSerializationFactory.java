package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StartMetastorageRepairRequestSerializationFactory implements MessageSerializationFactory<StartMetastorageRepairRequest> {
    private final SystemDisasterRecoveryMessagesFactory messageFactory;

    public StartMetastorageRepairRequestSerializationFactory(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StartMetastorageRepairRequest> createDeserializer() {
        return new StartMetastorageRepairRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StartMetastorageRepairRequest> createSerializer() {
        return StartMetastorageRepairRequestSerializer.INSTANCE;
    }
}
