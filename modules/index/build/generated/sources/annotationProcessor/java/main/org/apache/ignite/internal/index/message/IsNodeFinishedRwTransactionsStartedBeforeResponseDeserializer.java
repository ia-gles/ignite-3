package org.apache.ignite.internal.index.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class IsNodeFinishedRwTransactionsStartedBeforeResponseDeserializer implements MessageDeserializer<IsNodeFinishedRwTransactionsStartedBeforeResponse> {
    private final IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder msg;

    IsNodeFinishedRwTransactionsStartedBeforeResponseDeserializer(
            IndexMessagesFactory messageFactory) {
        this.msg = messageFactory.isNodeFinishedRwTransactionsStartedBeforeResponse();
    }

    @Override
    public Class<IsNodeFinishedRwTransactionsStartedBeforeResponse> klass() {
        return IsNodeFinishedRwTransactionsStartedBeforeResponse.class;
    }

    @Override
    public IsNodeFinishedRwTransactionsStartedBeforeResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("finished");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.finished(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(IsNodeFinishedRwTransactionsStartedBeforeResponse.class);
    }
}
