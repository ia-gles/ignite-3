package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class EvictIdempotentCommandsCacheCommandDeserializer implements MessageDeserializer<EvictIdempotentCommandsCacheCommand> {
    private final EvictIdempotentCommandsCacheCommandBuilder msg;

    EvictIdempotentCommandsCacheCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.evictIdempotentCommandsCacheCommand();
    }

    @Override
    public Class<EvictIdempotentCommandsCacheCommand> klass() {
        return EvictIdempotentCommandsCacheCommand.class;
    }

    @Override
    public EvictIdempotentCommandsCacheCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("evictionTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.evictionTimestamp(tmp);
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

        return reader.afterMessageRead(EvictIdempotentCommandsCacheCommand.class);
    }
}
