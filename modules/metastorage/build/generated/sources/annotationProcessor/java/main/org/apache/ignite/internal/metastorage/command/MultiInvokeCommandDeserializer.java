package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Iif;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MultiInvokeCommandDeserializer implements MessageDeserializer<MultiInvokeCommand> {
    private final MultiInvokeCommandBuilder msg;

    MultiInvokeCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.multiInvokeCommand();
    }

    @Override
    public Class<MultiInvokeCommand> klass() {
        return MultiInvokeCommand.class;
    }

    @Override
    public MultiInvokeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                CommandId tmp = reader.readMessage("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Iif tmp = reader.readMessage("iif");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.iif(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(MultiInvokeCommand.class);
    }
}
