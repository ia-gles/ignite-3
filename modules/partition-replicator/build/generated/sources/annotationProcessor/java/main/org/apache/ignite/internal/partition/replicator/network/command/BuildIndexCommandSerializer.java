package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BuildIndexCommandSerializer implements MessageSerializer<BuildIndexCommand> {
    public static final BuildIndexCommandSerializer INSTANCE;

    static {
        INSTANCE = new BuildIndexCommandSerializer();
    }

    private BuildIndexCommandSerializer() {
    }

    @Override
    public boolean writeMessage(BuildIndexCommand msg, MessageWriter writer) throws
            MessageMappingException {
        BuildIndexCommandImpl message = (BuildIndexCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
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
        }

        return true;
    }
}
