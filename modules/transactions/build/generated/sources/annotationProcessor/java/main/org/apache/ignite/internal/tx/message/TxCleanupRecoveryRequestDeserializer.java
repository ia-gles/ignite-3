package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class TxCleanupRecoveryRequestDeserializer implements MessageDeserializer<TxCleanupRecoveryRequest> {
    private final TxCleanupRecoveryRequestBuilder msg;

    TxCleanupRecoveryRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txCleanupRecoveryRequest();
    }

    @Override
    public Class<TxCleanupRecoveryRequest> klass() {
        return TxCleanupRecoveryRequest.class;
    }

    @Override
    public TxCleanupRecoveryRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxCleanupRecoveryRequest.class);
    }
}
