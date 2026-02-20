package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxStateResponseDeserializer implements MessageDeserializer<TxStateResponse> {
    private final TxStateResponseBuilder msg;

    TxStateResponseDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txStateResponse();
    }

    @Override
    public Class<TxStateResponse> klass() {
        return TxStateResponse.class;
    }

    @Override
    public TxStateResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                TransactionMetaMessage tmp = reader.readMessage("txStateMeta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txStateMeta(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxStateResponse.class);
    }
}
