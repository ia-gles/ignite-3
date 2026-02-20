package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Override;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;

class LocalTablePartitionStateRequestDeserializer implements MessageDeserializer<LocalTablePartitionStateRequest> {
    private final LocalTablePartitionStateRequestBuilder msg;

    LocalTablePartitionStateRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localTablePartitionStateRequest();
    }

    @Override
    public Class<LocalTablePartitionStateRequest> klass() {
        return LocalTablePartitionStateRequest.class;
    }

    @Override
    public LocalTablePartitionStateRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("catalogVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.catalogVersion(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Set<ZonePartitionIdMessage> tmp = reader.readSet("zonePartitionIds", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.zonePartitionIds(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalTablePartitionStateRequest.class);
    }
}
