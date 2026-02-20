package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CompactionCommandDeserializer implements MessageDeserializer<CompactionCommand> {
    private final CompactionCommandBuilder msg;

    CompactionCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.compactionCommand();
    }

    @Override
    public Class<CompactionCommand> klass() {
        return CompactionCommand.class;
    }

    @Override
    public CompactionCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("compactionRevision");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.compactionRevision(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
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

        return reader.afterMessageRead(CompactionCommand.class);
    }
}
