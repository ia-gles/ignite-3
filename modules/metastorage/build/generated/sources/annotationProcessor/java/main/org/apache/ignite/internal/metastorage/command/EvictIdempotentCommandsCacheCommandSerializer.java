package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class EvictIdempotentCommandsCacheCommandSerializer implements MessageSerializer<EvictIdempotentCommandsCacheCommand> {
    public static final EvictIdempotentCommandsCacheCommandSerializer INSTANCE;

    static {
        INSTANCE = new EvictIdempotentCommandsCacheCommandSerializer();
    }

    private EvictIdempotentCommandsCacheCommandSerializer() {
    }

    @Override
    public boolean writeMessage(EvictIdempotentCommandsCacheCommand msg, MessageWriter writer)
            throws MessageMappingException {
        EvictIdempotentCommandsCacheCommandImpl message = (EvictIdempotentCommandsCacheCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("evictionTimestamp", message.evictionTimestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeHybridTimestamp("safeTime", message.safeTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
