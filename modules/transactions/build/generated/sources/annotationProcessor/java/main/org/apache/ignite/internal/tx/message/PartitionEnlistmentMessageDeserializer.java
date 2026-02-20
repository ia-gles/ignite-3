package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class PartitionEnlistmentMessageDeserializer implements MessageDeserializer<PartitionEnlistmentMessage> {
    private final PartitionEnlistmentMessageBuilder msg;

    PartitionEnlistmentMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.partitionEnlistmentMessage();
    }

    @Override
    public Class<PartitionEnlistmentMessage> klass() {
        return PartitionEnlistmentMessage.class;
    }

    @Override
    public PartitionEnlistmentMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("primaryConsistentId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryConsistentId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Set<Integer> tmp = reader.readSet("tableIds", MessageCollectionItemType.INT);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableIds(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(PartitionEnlistmentMessage.class);
    }
}
