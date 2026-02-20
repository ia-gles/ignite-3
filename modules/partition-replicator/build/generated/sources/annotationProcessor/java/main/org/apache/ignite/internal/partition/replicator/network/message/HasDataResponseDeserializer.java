package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class HasDataResponseDeserializer implements MessageDeserializer<HasDataResponse> {
    private final HasDataResponseBuilder msg;

    HasDataResponseDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.hasDataResponse();
    }

    @Override
    public Class<HasDataResponse> klass() {
        return HasDataResponse.class;
    }

    @Override
    public HasDataResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("presenceString");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.presenceString(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(HasDataResponse.class);
    }
}
