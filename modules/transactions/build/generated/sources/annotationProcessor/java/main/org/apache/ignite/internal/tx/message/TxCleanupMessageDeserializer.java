package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class TxCleanupMessageDeserializer implements MessageDeserializer<TxCleanupMessage> {
    private final TxCleanupMessageBuilder msg;

    TxCleanupMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txCleanupMessage();
    }

    @Override
    public Class<TxCleanupMessage> klass() {
        return TxCleanupMessage.class;
    }

    @Override
    public TxCleanupMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("commit");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commit(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                HybridTimestamp tmp = reader.readHybridTimestamp("commitTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<EnlistedPartitionGroupMessage> tmp = reader.readList("groups", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groups(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxCleanupMessage.class);
    }
}
