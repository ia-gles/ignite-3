package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class StartMetastorageRepairResponseSerializationFactory implements MessageSerializationFactory<StartMetastorageRepairResponse> {
    private final SystemDisasterRecoveryMessagesFactory messageFactory;

    public StartMetastorageRepairResponseSerializationFactory(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<StartMetastorageRepairResponse> createDeserializer() {
        return new StartMetastorageRepairResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<StartMetastorageRepairResponse> createSerializer() {
        return StartMetastorageRepairResponseSerializer.INSTANCE;
    }
}
