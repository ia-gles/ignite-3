package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class LeaderChangeNotificationDeserializer implements MessageDeserializer<CliRequests.LeaderChangeNotification> {
    private final LeaderChangeNotificationBuilder msg;

    LeaderChangeNotificationDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.leaderChangeNotification();
    }

    @Override
    public Class<CliRequests.LeaderChangeNotification> klass() {
        return CliRequests.LeaderChangeNotification.class;
    }

    @Override
    public CliRequests.LeaderChangeNotification getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("groupIdByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupIdByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.LeaderChangeNotification.class);
    }
}
