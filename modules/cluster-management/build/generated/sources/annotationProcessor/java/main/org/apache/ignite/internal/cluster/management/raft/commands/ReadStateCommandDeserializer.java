package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ReadStateCommandDeserializer implements MessageDeserializer<ReadStateCommand> {
    private final ReadStateCommandBuilder msg;

    ReadStateCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.readStateCommand();
    }

    @Override
    public Class<ReadStateCommand> klass() {
        return ReadStateCommand.class;
    }

    @Override
    public ReadStateCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(ReadStateCommand.class);
    }
}
