package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class VacuumTxStatesCommandDeserializer implements MessageDeserializer<VacuumTxStatesCommand> {
    private final VacuumTxStatesCommandBuilder msg;

    VacuumTxStatesCommandDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.vacuumTxStatesCommand();
    }

    @Override
    public Class<VacuumTxStatesCommand> klass() {
        return VacuumTxStatesCommand.class;
    }

    @Override
    public VacuumTxStatesCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Set<UUID> tmp = reader.readSet("txIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txIds(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(VacuumTxStatesCommand.class);
    }
}
