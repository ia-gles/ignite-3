package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ZonePartitionIdMessageDeserializer implements MessageDeserializer<ZonePartitionIdMessage> {
    private final ZonePartitionIdMessageBuilder msg;

    ZonePartitionIdMessageDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.zonePartitionIdMessage();
    }

    @Override
    public Class<ZonePartitionIdMessage> klass() {
        return ZonePartitionIdMessage.class;
    }

    @Override
    public ZonePartitionIdMessage getMessage() {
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
                int tmp = reader.readInt("zoneId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.zoneId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ZonePartitionIdMessage.class);
    }
}
