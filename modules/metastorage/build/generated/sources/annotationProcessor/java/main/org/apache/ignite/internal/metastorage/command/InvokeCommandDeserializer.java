package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Condition;
import org.apache.ignite.internal.metastorage.dsl.Operation;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class InvokeCommandDeserializer implements MessageDeserializer<InvokeCommand> {
    private final InvokeCommandBuilder msg;

    InvokeCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.invokeCommand();
    }

    @Override
    public Class<InvokeCommand> klass() {
        return InvokeCommand.class;
    }

    @Override
    public InvokeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Condition tmp = reader.readMessage("condition");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.condition(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                List<Operation> tmp = reader.readList("failure", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.failure(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                CommandId tmp = reader.readMessage("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                List<Operation> tmp = reader.readList("success", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.success(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(InvokeCommand.class);
    }
}
