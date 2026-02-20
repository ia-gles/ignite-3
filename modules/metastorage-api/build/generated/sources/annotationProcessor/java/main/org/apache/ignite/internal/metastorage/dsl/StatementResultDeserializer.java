package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StatementResultDeserializer implements MessageDeserializer<StatementResult> {
    private final StatementResultBuilder msg;

    StatementResultDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.statementResult();
    }

    @Override
    public Class<StatementResult> klass() {
        return StatementResult.class;
    }

    @Override
    public StatementResult getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ByteBuffer tmp = reader.readByteBuffer("result");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.result(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(StatementResult.class);
    }
}
