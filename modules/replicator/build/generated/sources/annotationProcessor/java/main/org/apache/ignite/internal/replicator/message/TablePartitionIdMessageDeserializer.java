package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TablePartitionIdMessageDeserializer implements MessageDeserializer<TablePartitionIdMessage> {
    private final TablePartitionIdMessageBuilder msg;

    TablePartitionIdMessageDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.tablePartitionIdMessage();
    }

    @Override
    public Class<TablePartitionIdMessage> klass() {
        return TablePartitionIdMessage.class;
    }

    @Override
    public TablePartitionIdMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("partitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TablePartitionIdMessage.class);
    }
}
