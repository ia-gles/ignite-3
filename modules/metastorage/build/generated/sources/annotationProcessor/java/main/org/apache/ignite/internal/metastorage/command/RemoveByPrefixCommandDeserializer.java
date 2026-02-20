package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class RemoveByPrefixCommandDeserializer implements MessageDeserializer<RemoveByPrefixCommand> {
    private final RemoveByPrefixCommandBuilder msg;

    RemoveByPrefixCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.removeByPrefixCommand();
    }

    @Override
    public Class<RemoveByPrefixCommand> klass() {
        return RemoveByPrefixCommand.class;
    }

    @Override
    public RemoveByPrefixCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ByteBuffer tmp = reader.readByteBuffer("prefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.prefix(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RemoveByPrefixCommand.class);
    }
}
