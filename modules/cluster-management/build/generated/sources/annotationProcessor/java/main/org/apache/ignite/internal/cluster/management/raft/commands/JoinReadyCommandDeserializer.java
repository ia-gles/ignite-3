package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JoinReadyCommandDeserializer implements MessageDeserializer<JoinReadyCommand> {
    private final JoinReadyCommandBuilder msg;

    JoinReadyCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.joinReadyCommand();
    }

    @Override
    public Class<JoinReadyCommand> klass() {
        return JoinReadyCommand.class;
    }

    @Override
    public JoinReadyCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterNodeMessage tmp = reader.readMessage("node");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.node(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(JoinReadyCommand.class);
    }
}
