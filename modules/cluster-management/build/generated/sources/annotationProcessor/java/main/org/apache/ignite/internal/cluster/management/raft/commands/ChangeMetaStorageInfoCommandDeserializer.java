package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.util.Set;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ChangeMetaStorageInfoCommandDeserializer implements MessageDeserializer<ChangeMetaStorageInfoCommand> {
    private final ChangeMetaStorageInfoCommandBuilder msg;

    ChangeMetaStorageInfoCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.changeMetaStorageInfoCommand();
    }

    @Override
    public Class<ChangeMetaStorageInfoCommand> klass() {
        return ChangeMetaStorageInfoCommand.class;
    }

    @Override
    public ChangeMetaStorageInfoCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Set<String> tmp = reader.readSet("metaStorageNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metaStorageNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Long tmp = reader.readBoxedLong("metastorageRepairingConfigIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metastorageRepairingConfigIndex(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ChangeMetaStorageInfoCommand.class);
    }
}
