package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class InitCmgStateCommandSerializer implements MessageSerializer<InitCmgStateCommand> {
    public static final InitCmgStateCommandSerializer INSTANCE;

    static {
        INSTANCE = new InitCmgStateCommandSerializer();
    }

    private InitCmgStateCommandSerializer() {
    }

    @Override
    public boolean writeMessage(InitCmgStateCommand msg, MessageWriter writer) throws
            MessageMappingException {
        InitCmgStateCommandImpl message = (InitCmgStateCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("clusterState", message.clusterState());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("node", message.node());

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
