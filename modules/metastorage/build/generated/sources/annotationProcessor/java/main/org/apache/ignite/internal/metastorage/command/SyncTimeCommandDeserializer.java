package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class SyncTimeCommandDeserializer implements MessageDeserializer<SyncTimeCommand> {
    private final SyncTimeCommandBuilder msg;

    SyncTimeCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.syncTimeCommand();
    }

    @Override
    public Class<SyncTimeCommand> klass() {
        return SyncTimeCommand.class;
    }

    @Override
    public SyncTimeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("initiatorTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTerm(tmp);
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

        return reader.afterMessageRead(SyncTimeCommand.class);
    }
}
