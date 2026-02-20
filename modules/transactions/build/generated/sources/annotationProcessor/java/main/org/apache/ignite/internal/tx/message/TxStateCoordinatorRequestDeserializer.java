package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxStateCoordinatorRequestDeserializer implements MessageDeserializer<TxStateCoordinatorRequest> {
    private final TxStateCoordinatorRequestBuilder msg;

    TxStateCoordinatorRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txStateCoordinatorRequest();
    }

    @Override
    public Class<TxStateCoordinatorRequest> klass() {
        return TxStateCoordinatorRequest.class;
    }

    @Override
    public TxStateCoordinatorRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("readTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxStateCoordinatorRequest.class);
    }
}
