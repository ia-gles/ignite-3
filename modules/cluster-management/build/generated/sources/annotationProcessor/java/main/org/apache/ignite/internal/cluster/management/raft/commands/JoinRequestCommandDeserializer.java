package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.cluster.management.ClusterTag;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JoinRequestCommandDeserializer implements MessageDeserializer<JoinRequestCommand> {
    private final JoinRequestCommandBuilder msg;

    JoinRequestCommandDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.joinRequestCommand();
    }

    @Override
    public Class<JoinRequestCommand> klass() {
        return JoinRequestCommand.class;
    }

    @Override
    public JoinRequestCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterTag tmp = reader.readMessage("clusterTag");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterTag(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ClusterNodeMessage tmp = reader.readMessage("node");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.node(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("version");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.version(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(JoinRequestCommand.class);
    }
}
