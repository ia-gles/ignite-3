package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ErrorTimestampAwareReplicaResponseDeserializer implements MessageDeserializer<ErrorTimestampAwareReplicaResponse> {
    private final ErrorTimestampAwareReplicaResponseBuilder msg;

    ErrorTimestampAwareReplicaResponseDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.errorTimestampAwareReplicaResponse();
    }

    @Override
    public Class<ErrorTimestampAwareReplicaResponse> klass() {
        return ErrorTimestampAwareReplicaResponse.class;
    }

    @Override
    public ErrorTimestampAwareReplicaResponse getMessage() {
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
            case 1: {
                byte[] tmp = reader.readByteArray("throwableByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.throwableByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ErrorTimestampAwareReplicaResponse.class);
    }
}
