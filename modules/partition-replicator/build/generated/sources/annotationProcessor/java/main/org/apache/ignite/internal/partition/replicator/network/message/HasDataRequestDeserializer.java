package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class HasDataRequestDeserializer implements MessageDeserializer<HasDataRequest> {
    private final HasDataRequestBuilder msg;

    HasDataRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.hasDataRequest();
    }

    @Override
    public Class<HasDataRequest> klass() {
        return HasDataRequest.class;
    }

    @Override
    public HasDataRequest getMessage() {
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

        return reader.afterMessageRead(HasDataRequest.class);
    }
}
