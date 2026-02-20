package org.apache.ignite.internal.index.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class IsNodeFinishedRwTransactionsStartedBeforeRequestDeserializer implements MessageDeserializer<IsNodeFinishedRwTransactionsStartedBeforeRequest> {
    private final IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder msg;

    IsNodeFinishedRwTransactionsStartedBeforeRequestDeserializer(
            IndexMessagesFactory messageFactory) {
        this.msg = messageFactory.isNodeFinishedRwTransactionsStartedBeforeRequest();
    }

    @Override
    public Class<IsNodeFinishedRwTransactionsStartedBeforeRequest> klass() {
        return IsNodeFinishedRwTransactionsStartedBeforeRequest.class;
    }

    @Override
    public IsNodeFinishedRwTransactionsStartedBeforeRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("targetCatalogVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.targetCatalogVersion(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(IsNodeFinishedRwTransactionsStartedBeforeRequest.class);
    }
}
