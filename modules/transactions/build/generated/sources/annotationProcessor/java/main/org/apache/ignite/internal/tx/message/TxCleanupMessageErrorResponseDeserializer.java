package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxCleanupMessageErrorResponseDeserializer implements MessageDeserializer<TxCleanupMessageErrorResponse> {
    private final TxCleanupMessageErrorResponseBuilder msg;

    TxCleanupMessageErrorResponseDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txCleanupMessageErrorResponse();
    }

    @Override
    public Class<TxCleanupMessageErrorResponse> klass() {
        return TxCleanupMessageErrorResponse.class;
    }

    @Override
    public TxCleanupMessageErrorResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                CleanupReplicatedInfoMessage tmp = reader.readMessage("result");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.result(tmp);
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
            case 3: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxCleanupMessageErrorResponse.class);
    }
}
