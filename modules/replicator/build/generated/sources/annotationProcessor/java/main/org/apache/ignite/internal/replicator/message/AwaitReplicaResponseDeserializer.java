package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class AwaitReplicaResponseDeserializer implements MessageDeserializer<AwaitReplicaResponse> {
    private final AwaitReplicaResponseBuilder msg;

    AwaitReplicaResponseDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.awaitReplicaResponse();
    }

    @Override
    public Class<AwaitReplicaResponse> klass() {
        return AwaitReplicaResponse.class;
    }

    @Override
    public AwaitReplicaResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("resultByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.resultByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(AwaitReplicaResponse.class);
    }
}
