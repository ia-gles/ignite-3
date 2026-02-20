package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxCleanupMessageResponseDeserializer implements MessageDeserializer<TxCleanupMessageResponse> {
    private final TxCleanupMessageResponseBuilder msg;

    TxCleanupMessageResponseDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txCleanupMessageResponse();
    }

    @Override
    public Class<TxCleanupMessageResponse> klass() {
        return TxCleanupMessageResponse.class;
    }

    @Override
    public TxCleanupMessageResponse getMessage() {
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
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxCleanupMessageResponse.class);
    }
}
