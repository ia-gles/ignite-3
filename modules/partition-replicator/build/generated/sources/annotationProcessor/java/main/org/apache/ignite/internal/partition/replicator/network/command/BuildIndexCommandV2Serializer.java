package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BuildIndexCommandV2Serializer implements MessageSerializer<BuildIndexCommandV2> {
    public static final BuildIndexCommandV2Serializer INSTANCE;

    static {
        INSTANCE = new BuildIndexCommandV2Serializer();
    }

    private BuildIndexCommandV2Serializer() {
    }

    @Override
    public boolean writeMessage(BuildIndexCommandV2 msg, MessageWriter writer) throws
            MessageMappingException {
        BuildIndexCommandV2Impl message = (BuildIndexCommandV2Impl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("finish", message.finish());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("indexId", message.indexId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeList("rowIds", message.rowIds(), MessageCollectionItemType.UUID);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
