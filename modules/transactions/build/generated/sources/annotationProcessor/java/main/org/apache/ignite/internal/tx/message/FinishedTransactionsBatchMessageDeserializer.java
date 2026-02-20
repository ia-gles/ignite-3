package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.Collection;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class FinishedTransactionsBatchMessageDeserializer implements MessageDeserializer<FinishedTransactionsBatchMessage> {
    private final FinishedTransactionsBatchMessageBuilder msg;

    FinishedTransactionsBatchMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.finishedTransactionsBatchMessage();
    }

    @Override
    public Class<FinishedTransactionsBatchMessage> klass() {
        return FinishedTransactionsBatchMessage.class;
    }

    @Override
    public FinishedTransactionsBatchMessage getMessage() {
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
                Collection<UUID> tmp = reader.readCollection("transactions", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.transactions(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(FinishedTransactionsBatchMessage.class);
    }
}
