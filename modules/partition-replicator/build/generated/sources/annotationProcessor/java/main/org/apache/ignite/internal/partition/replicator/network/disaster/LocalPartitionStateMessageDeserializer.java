package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.TablePartitionIdMessage;
import org.apache.ignite.internal.replicator.message.ZonePartitionIdMessage;

class LocalPartitionStateMessageDeserializer implements MessageDeserializer<LocalPartitionStateMessage> {
    private final LocalPartitionStateMessageBuilder msg;

    LocalPartitionStateMessageDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.localPartitionStateMessage();
    }

    @Override
    public Class<LocalPartitionStateMessage> klass() {
        return LocalPartitionStateMessage.class;
    }

    @Override
    public LocalPartitionStateMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("estimatedRows");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.estimatedRows(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("logIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.logIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                TablePartitionIdMessage tmp = reader.readMessage("partitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                int shiftedId = reader.readInt("state");

                if (!reader.isLastRead()) {
                    return false;
                }

                LocalPartitionStateEnum tmp = shiftedId == 0 ? null : LocalPartitionStateEnum.fromId(shiftedId - 1);

                msg.state(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                ZonePartitionIdMessage tmp = reader.readMessage("zonePartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.zonePartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalPartitionStateMessage.class);
    }
}
