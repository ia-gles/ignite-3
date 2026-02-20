package org.apache.ignite.internal.replicator.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ErrorReplicaResponseDeserializer implements MessageDeserializer<ErrorReplicaResponse> {
    private final ErrorReplicaResponseBuilder msg;

    ErrorReplicaResponseDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.errorReplicaResponse();
    }

    @Override
    public Class<ErrorReplicaResponse> klass() {
        return ErrorReplicaResponse.class;
    }

    @Override
    public ErrorReplicaResponse getMessage() {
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
        }

        return reader.afterMessageRead(ErrorReplicaResponse.class);
    }
}
