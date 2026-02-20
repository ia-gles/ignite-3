package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.Map;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;

class LocalTablePartitionStateMessageDeserializer implements MessageDeserializer<LocalTablePartitionStateMessage> {
    private final LocalTablePartitionStateMessageBuilder msg;

    LocalTablePartitionStateMessageDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localTablePartitionStateMessage();
    }

    @Override
    public Class<LocalTablePartitionStateMessage> klass() {
        return LocalTablePartitionStateMessage.class;
    }

    @Override
    public LocalTablePartitionStateMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Map<TablePartitionIdMessage, Long> tmp = reader.readMap("tablePartitionIdToEstimatedRowsMap", MessageCollectionItemType.MSG, MessageCollectionItemType.LONG, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tablePartitionIdToEstimatedRowsMap(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalTablePartitionStateMessage.class);
    }
}
