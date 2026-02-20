package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class CleanupReplicatedInfoMessageDeserializer implements MessageDeserializer<CleanupReplicatedInfoMessage> {
    private final CleanupReplicatedInfoMessageBuilder msg;

    CleanupReplicatedInfoMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.cleanupReplicatedInfoMessage();
    }

    @Override
    public Class<CleanupReplicatedInfoMessage> klass() {
        return CleanupReplicatedInfoMessage.class;
    }

    @Override
    public CleanupReplicatedInfoMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<ReplicationGroupIdMessage> tmp = reader.readList("partitions", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitions(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CleanupReplicatedInfoMessage.class);
    }
}
