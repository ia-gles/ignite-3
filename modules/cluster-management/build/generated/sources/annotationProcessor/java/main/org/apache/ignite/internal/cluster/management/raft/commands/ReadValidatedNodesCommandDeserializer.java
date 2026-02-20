package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ReadValidatedNodesCommandDeserializer implements MessageDeserializer<ReadValidatedNodesCommand> {
    private final ReadValidatedNodesCommandBuilder msg;

    ReadValidatedNodesCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.readValidatedNodesCommand();
    }

    @Override
    public Class<ReadValidatedNodesCommand> klass() {
        return ReadValidatedNodesCommand.class;
    }

    @Override
    public ReadValidatedNodesCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(ReadValidatedNodesCommand.class);
    }
}
