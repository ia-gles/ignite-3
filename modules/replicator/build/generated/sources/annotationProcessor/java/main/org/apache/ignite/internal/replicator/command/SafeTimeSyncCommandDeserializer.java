package org.apache.ignite.internal.replicator.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.replicator.message.ReplicaMessagesFactory;

class SafeTimeSyncCommandDeserializer implements MessageDeserializer<SafeTimeSyncCommand> {
    private final SafeTimeSyncCommandBuilder msg;

    SafeTimeSyncCommandDeserializer(ReplicaMessagesFactory messageFactory) {
        this.msg = messageFactory.safeTimeSyncCommand();
    }

    @Override
    public Class<SafeTimeSyncCommand> klass() {
        return SafeTimeSyncCommand.class;
    }

    @Override
    public SafeTimeSyncCommand getMessage() {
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
        }

        return reader.afterMessageRead(SafeTimeSyncCommand.class);
    }
}
