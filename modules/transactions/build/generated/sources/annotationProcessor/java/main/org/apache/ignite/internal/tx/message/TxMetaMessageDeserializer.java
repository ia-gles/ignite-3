package org.apache.ignite.internal.tx.message;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.tx.TxState;

class TxMetaMessageDeserializer implements MessageDeserializer<TxMetaMessage> {
    private final TxMetaMessageBuilder msg;

    TxMetaMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txMetaMessage();
    }

    @Override
    public Class<TxMetaMessage> klass() {
        return TxMetaMessage.class;
    }

    @Override
    public TxMetaMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("commitTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                List<EnlistedPartitionGroupMessage> tmp = reader.readList("enlistedPartitions", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistedPartitions(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                int shiftedId = reader.readInt("txState");

                if (!reader.isLastRead()) {
                    return false;
                }

                TxState tmp = shiftedId == 0 ? null : TxState.fromId(shiftedId - 1);

                msg.txState(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TxMetaMessage.class);
    }
}
