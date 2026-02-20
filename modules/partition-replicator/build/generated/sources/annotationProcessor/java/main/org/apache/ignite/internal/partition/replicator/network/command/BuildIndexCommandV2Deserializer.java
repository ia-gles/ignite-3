package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class BuildIndexCommandV2Deserializer implements MessageDeserializer<BuildIndexCommandV2> {
    private final BuildIndexCommandV2Builder msg;

    BuildIndexCommandV2Deserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.buildIndexCommandV2();
    }

    @Override
    public Class<BuildIndexCommandV2> klass() {
        return BuildIndexCommandV2.class;
    }

    @Override
    public BuildIndexCommandV2 getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("finish");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.finish(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("indexId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.indexId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<UUID> tmp = reader.readList("rowIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rowIds(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(BuildIndexCommandV2.class);
    }
}
