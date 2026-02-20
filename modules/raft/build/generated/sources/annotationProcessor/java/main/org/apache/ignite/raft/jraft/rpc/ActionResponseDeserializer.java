package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ActionResponseDeserializer implements MessageDeserializer<ActionResponse> {
    private final ActionResponseBuilder msg;

    ActionResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.actionResponse();
    }

    @Override
    public Class<ActionResponse> klass() {
        return ActionResponse.class;
    }

    @Override
    public ActionResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("resultByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.resultByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ActionResponse.class);
    }
}
