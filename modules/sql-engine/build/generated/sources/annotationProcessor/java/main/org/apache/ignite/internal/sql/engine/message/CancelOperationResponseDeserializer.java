package org.apache.ignite.internal.sql.engine.message;

import java.lang.Boolean;
import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CancelOperationResponseDeserializer implements MessageDeserializer<CancelOperationResponse> {
    private final CancelOperationResponseBuilder msg;

    CancelOperationResponseDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.cancelOperationResponse();
    }

    @Override
    public Class<CancelOperationResponse> klass() {
        return CancelOperationResponse.class;
    }

    @Override
    public CancelOperationResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("errorByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Boolean tmp = reader.readBoxedBoolean("result");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.result(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CancelOperationResponse.class);
    }
}
