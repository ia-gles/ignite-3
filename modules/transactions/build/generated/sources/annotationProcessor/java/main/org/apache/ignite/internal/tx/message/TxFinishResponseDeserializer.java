package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxFinishResponseDeserializer implements MessageDeserializer<TxFinishResponse> {
    private final TxFinishResponseBuilder msg;

    TxFinishResponseDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txFinishResponse();
    }

    @Override
    public Class<TxFinishResponse> klass() {
        return TxFinishResponse.class;
    }

    @Override
    public TxFinishResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("errorMessage");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorMessage(tmp);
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

        return reader.afterMessageRead(TxFinishResponse.class);
    }
}
