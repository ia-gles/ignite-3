package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class UpdateDeserializer implements MessageDeserializer<Update> {
    private final UpdateBuilder msg;

    UpdateDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.update();
    }

    @Override
    public Class<Update> klass() {
        return Update.class;
    }

    @Override
    public Update getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<Operation> tmp = reader.readList("operations", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.operations(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                StatementResult tmp = reader.readMessage("result");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.result(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(Update.class);
    }
}
