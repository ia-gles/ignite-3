package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class VacuumTxStatesCommandSerializer implements MessageSerializer<VacuumTxStatesCommand> {
    public static final VacuumTxStatesCommandSerializer INSTANCE;

    static {
        INSTANCE = new VacuumTxStatesCommandSerializer();
    }

    private VacuumTxStatesCommandSerializer() {
    }

    @Override
    public boolean writeMessage(VacuumTxStatesCommand msg, MessageWriter writer) throws
            MessageMappingException {
        VacuumTxStatesCommandImpl message = (VacuumTxStatesCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("txIds", message.txIds(), MessageCollectionItemType.UUID);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
