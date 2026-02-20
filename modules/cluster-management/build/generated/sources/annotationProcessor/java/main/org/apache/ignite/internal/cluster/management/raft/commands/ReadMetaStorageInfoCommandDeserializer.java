package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ReadMetaStorageInfoCommandDeserializer implements MessageDeserializer<ReadMetaStorageInfoCommand> {
    private final ReadMetaStorageInfoCommandBuilder msg;

    ReadMetaStorageInfoCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.readMetaStorageInfoCommand();
    }

    @Override
    public Class<ReadMetaStorageInfoCommand> klass() {
        return ReadMetaStorageInfoCommand.class;
    }

    @Override
    public ReadMetaStorageInfoCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(ReadMetaStorageInfoCommand.class);
    }
}
