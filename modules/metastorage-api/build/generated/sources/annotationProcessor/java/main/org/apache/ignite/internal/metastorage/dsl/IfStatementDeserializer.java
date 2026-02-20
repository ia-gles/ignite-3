package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class IfStatementDeserializer implements MessageDeserializer<Statement.IfStatement> {
    private final IfStatementBuilder msg;

    IfStatementDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.ifStatement();
    }

    @Override
    public Class<Statement.IfStatement> klass() {
        return Statement.IfStatement.class;
    }

    @Override
    public Statement.IfStatement getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Iif tmp = reader.readMessage("iif");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.iif(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(Statement.IfStatement.class);
    }
}
