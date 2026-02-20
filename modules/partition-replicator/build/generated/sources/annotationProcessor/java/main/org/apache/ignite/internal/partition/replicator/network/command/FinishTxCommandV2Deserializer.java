package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.tx.message.EnlistedPartitionGroupMessage;

class FinishTxCommandV2Deserializer implements MessageDeserializer<FinishTxCommandV2> {
    private final FinishTxCommandV2Builder msg;

    FinishTxCommandV2Deserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.finishTxCommandV2();
    }

    @Override
    public Class<FinishTxCommandV2> klass() {
        return FinishTxCommandV2.class;
    }

    @Override
    public FinishTxCommandV2 getMessage() {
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
                boolean tmp = reader.readBoolean("full");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.full(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                List<EnlistedPartitionGroupMessage> tmp = reader.readList("partitions", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitions(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(FinishTxCommandV2.class);
    }
}
