package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class UpdateCommandV2Deserializer implements MessageDeserializer<UpdateCommandV2> {
    private final UpdateCommandV2Builder msg;

    UpdateCommandV2Deserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.updateCommandV2();
    }

    @Override
    public Class<UpdateCommandV2> klass() {
        return UpdateCommandV2.class;
    }

    @Override
    public UpdateCommandV2 getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("full");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.full(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Long tmp = reader.readBoxedLong("leaseStartTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaseStartTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                TimedBinaryRowMessage tmp = reader.readMessage("messageRowToUpdate");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.messageRowToUpdate(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                UUID tmp = reader.readUuid("rowUuid");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rowUuid(tmp);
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
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                ReplicationGroupIdMessage tmp = reader.readMessage("tablePartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                UUID tmp = reader.readUuid("txCoordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txCoordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(UpdateCommandV2.class);
    }
}
