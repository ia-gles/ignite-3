package org.apache.ignite.internal.disaster.system.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StartMetastorageRepairResponseDeserializer implements MessageDeserializer<StartMetastorageRepairResponse> {
    private final StartMetastorageRepairResponseBuilder msg;

    StartMetastorageRepairResponseDeserializer(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.msg = messageFactory.startMetastorageRepairResponse();
    }

    @Override
    public Class<StartMetastorageRepairResponse> klass() {
        return StartMetastorageRepairResponse.class;
    }

    @Override
    public StartMetastorageRepairResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("raftIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.raftIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("raftTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.raftTerm(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(StartMetastorageRepairResponse.class);
    }
}
