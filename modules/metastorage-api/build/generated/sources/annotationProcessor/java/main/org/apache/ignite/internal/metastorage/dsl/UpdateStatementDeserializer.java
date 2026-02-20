package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class UpdateStatementDeserializer implements MessageDeserializer<Statement.UpdateStatement> {
    private final UpdateStatementBuilder msg;

    UpdateStatementDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.updateStatement();
    }

    @Override
    public Class<Statement.UpdateStatement> klass() {
        return Statement.UpdateStatement.class;
    }

    @Override
    public Statement.UpdateStatement getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Update tmp = reader.readMessage("update");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.update(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(Statement.UpdateStatement.class);
    }
}
