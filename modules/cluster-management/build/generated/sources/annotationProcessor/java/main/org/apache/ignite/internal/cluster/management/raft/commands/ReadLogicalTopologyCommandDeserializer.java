package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ReadLogicalTopologyCommandDeserializer implements MessageDeserializer<ReadLogicalTopologyCommand> {
    private final ReadLogicalTopologyCommandBuilder msg;

    ReadLogicalTopologyCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.readLogicalTopologyCommand();
    }

    @Override
    public Class<ReadLogicalTopologyCommand> klass() {
        return ReadLogicalTopologyCommand.class;
    }

    @Override
    public ReadLogicalTopologyCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(ReadLogicalTopologyCommand.class);
    }
}
