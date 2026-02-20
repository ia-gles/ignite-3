package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ChangeMetaStorageInfoCommandSerializer implements MessageSerializer<ChangeMetaStorageInfoCommand> {
    public static final ChangeMetaStorageInfoCommandSerializer INSTANCE;

    static {
        INSTANCE = new ChangeMetaStorageInfoCommandSerializer();
    }

    private ChangeMetaStorageInfoCommandSerializer() {
    }

    @Override
    public boolean writeMessage(ChangeMetaStorageInfoCommand msg, MessageWriter writer) throws
            MessageMappingException {
        ChangeMetaStorageInfoCommandImpl message = (ChangeMetaStorageInfoCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("metaStorageNodes", message.metaStorageNodes(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoxedLong("metastorageRepairingConfigIndex", message.metastorageRepairingConfigIndex());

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
