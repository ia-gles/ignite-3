package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class EnlistedPartitionGroupMessageDeserializer implements MessageDeserializer<EnlistedPartitionGroupMessage> {
    private final EnlistedPartitionGroupMessageBuilder msg;

    EnlistedPartitionGroupMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.enlistedPartitionGroupMessage();
    }

    @Override
    public Class<EnlistedPartitionGroupMessage> klass() {
        return EnlistedPartitionGroupMessage.class;
    }

    @Override
    public EnlistedPartitionGroupMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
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

        return reader.afterMessageRead(EnlistedPartitionGroupMessage.class);
    }
}
