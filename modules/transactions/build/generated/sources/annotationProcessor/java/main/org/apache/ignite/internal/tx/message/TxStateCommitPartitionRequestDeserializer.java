package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class TxStateCommitPartitionRequestDeserializer implements MessageDeserializer<TxStateCommitPartitionRequest> {
    private final TxStateCommitPartitionRequestBuilder msg;

    TxStateCommitPartitionRequestDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txStateCommitPartitionRequest();
    }

    @Override
    public Class<TxStateCommitPartitionRequest> klass() {
        return TxStateCommitPartitionRequest.class;
    }

    @Override
    public TxStateCommitPartitionRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxStateCommitPartitionRequest.class);
    }
}
