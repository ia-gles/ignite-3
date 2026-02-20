package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class LocalPartitionStatesResponseDeserializer implements MessageDeserializer<LocalPartitionStatesResponse> {
    private final LocalPartitionStatesResponseBuilder msg;

    LocalPartitionStatesResponseDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localPartitionStatesResponse();
    }

    @Override
    public Class<LocalPartitionStatesResponse> klass() {
        return LocalPartitionStatesResponse.class;
    }

    @Override
    public LocalPartitionStatesResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<LocalPartitionStateMessage> tmp = reader.readList("states", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.states(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalPartitionStatesResponse.class);
    }
}
