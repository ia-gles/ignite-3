package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class LocalPartitionStatesRequestDeserializer implements MessageDeserializer<LocalPartitionStatesRequest> {
    private final LocalPartitionStatesRequestBuilder msg;

    LocalPartitionStatesRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localPartitionStatesRequest();
    }

    @Override
    public Class<LocalPartitionStatesRequest> klass() {
        return LocalPartitionStatesRequest.class;
    }

    @Override
    public LocalPartitionStatesRequest getMessage() {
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
                Set<Integer> tmp = reader.readSet("partitionIds", MessageCollectionItemType.INT);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitionIds(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Set<Integer> tmp = reader.readSet("zoneIds", MessageCollectionItemType.INT);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.zoneIds(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalPartitionStatesRequest.class);
    }
}
