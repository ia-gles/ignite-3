package org.apache.ignite.internal.tx.message;

import java.lang.Boolean;
import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tx.TxState;

class TxStateMetaFinishingMessageDeserializer implements MessageDeserializer<TxStateMetaFinishingMessage> {
    private final TxStateMetaFinishingMessageBuilder msg;

    TxStateMetaFinishingMessageDeserializer(TxMessagesFactory messageFactory) {
        this.msg = messageFactory.txStateMetaFinishingMessage();
    }

    @Override
    public Class<TxStateMetaFinishingMessage> klass() {
        return TxStateMetaFinishingMessage.class;
    }

    @Override
    public TxStateMetaFinishingMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Long tmp = reader.readBoxedLong("cleanupCompletionTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cleanupCompletionTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("commitTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Long tmp = reader.readBoxedLong("initialVacuumObservationTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initialVacuumObservationTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Boolean tmp = reader.readBoxedBoolean("isFinishedDueToTimeout");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.isFinishedDueToTimeout(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                UUID tmp = reader.readUuid("txCoordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txCoordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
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

        return reader.afterMessageRead(TxStateMetaFinishingMessage.class);
    }
}
