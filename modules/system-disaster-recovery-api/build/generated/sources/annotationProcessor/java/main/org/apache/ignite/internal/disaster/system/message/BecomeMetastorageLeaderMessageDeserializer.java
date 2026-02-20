package org.apache.ignite.internal.disaster.system.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class BecomeMetastorageLeaderMessageDeserializer implements MessageDeserializer<BecomeMetastorageLeaderMessage> {
    private final BecomeMetastorageLeaderMessageBuilder msg;

    BecomeMetastorageLeaderMessageDeserializer(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.msg = messageFactory.becomeMetastorageLeaderMessage();
    }

    @Override
    public Class<BecomeMetastorageLeaderMessage> klass() {
        return BecomeMetastorageLeaderMessage.class;
    }

    @Override
    public BecomeMetastorageLeaderMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Set<String> tmp = reader.readSet("targetVotingSet", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.targetVotingSet(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("termBeforeChange");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.termBeforeChange(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(BecomeMetastorageLeaderMessage.class);
    }
}
