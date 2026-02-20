package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Override;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class LocalTablePartitionStateResponseDeserializer implements MessageDeserializer<LocalTablePartitionStateResponse> {
    private final LocalTablePartitionStateResponseBuilder msg;

    LocalTablePartitionStateResponseDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localTablePartitionStateResponse();
    }

    @Override
    public Class<LocalTablePartitionStateResponse> klass() {
        return LocalTablePartitionStateResponse.class;
    }

    @Override
    public LocalTablePartitionStateResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Set<LocalTablePartitionStateMessage> tmp = reader.readSet("states", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.states(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalTablePartitionStateResponse.class);
    }
}
