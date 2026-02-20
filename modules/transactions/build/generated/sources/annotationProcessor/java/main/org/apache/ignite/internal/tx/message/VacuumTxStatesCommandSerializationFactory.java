package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class VacuumTxStatesCommandSerializationFactory implements MessageSerializationFactory<VacuumTxStatesCommand> {
    private final TxMessagesFactory messageFactory;

    public VacuumTxStatesCommandSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<VacuumTxStatesCommand> createDeserializer() {
        return new VacuumTxStatesCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<VacuumTxStatesCommand> createSerializer() {
        return VacuumTxStatesCommandSerializer.INSTANCE;
    }
}
