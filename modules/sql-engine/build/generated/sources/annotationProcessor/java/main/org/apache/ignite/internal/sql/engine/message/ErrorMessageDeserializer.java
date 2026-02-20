package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ErrorMessageDeserializer implements MessageDeserializer<ErrorMessage> {
    private final ErrorMessageBuilder msg;

    ErrorMessageDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.errorMessage();
    }

    @Override
    public Class<ErrorMessage> klass() {
        return ErrorMessage.class;
    }

    @Override
    public ErrorMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("code");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.code(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("executionToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.executionToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("fragmentId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.fragmentId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("message");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.message(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                UUID tmp = reader.readUuid("queryId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.queryId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                UUID tmp = reader.readUuid("traceId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.traceId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ErrorMessage.class);
    }
}
