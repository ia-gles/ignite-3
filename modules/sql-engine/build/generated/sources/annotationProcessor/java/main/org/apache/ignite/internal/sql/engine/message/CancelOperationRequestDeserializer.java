package org.apache.ignite.internal.sql.engine.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CancelOperationRequestDeserializer implements MessageDeserializer<CancelOperationRequest> {
    private final CancelOperationRequestBuilder msg;

    CancelOperationRequestDeserializer(SqlQueryMessagesFactory messageFactory) {
        this.msg = messageFactory.cancelOperationRequest();
    }

    @Override
    public Class<CancelOperationRequest> klass() {
        return CancelOperationRequest.class;
    }

    @Override
    public CancelOperationRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("operationId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.operationId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("typeId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.typeId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CancelOperationRequest.class);
    }
}
