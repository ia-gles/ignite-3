package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.ClusterState;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InitCmgStateCommandDeserializer implements MessageDeserializer<InitCmgStateCommand> {
    private final InitCmgStateCommandBuilder msg;

    InitCmgStateCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.initCmgStateCommand();
    }

    @Override
    public Class<InitCmgStateCommand> klass() {
        return InitCmgStateCommand.class;
    }

    @Override
    public InitCmgStateCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterState tmp = reader.readMessage("clusterState");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterState(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ClusterNodeMessage tmp = reader.readMessage("node");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.node(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(InitCmgStateCommand.class);
    }
}
