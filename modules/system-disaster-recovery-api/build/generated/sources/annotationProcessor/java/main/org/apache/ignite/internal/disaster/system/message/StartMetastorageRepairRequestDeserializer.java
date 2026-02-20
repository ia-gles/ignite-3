package org.apache.ignite.internal.disaster.system.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class StartMetastorageRepairRequestDeserializer implements MessageDeserializer<StartMetastorageRepairRequest> {
    private final StartMetastorageRepairRequestBuilder msg;

    StartMetastorageRepairRequestDeserializer(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.msg = messageFactory.startMetastorageRepairRequest();
    }

    @Override
    public Class<StartMetastorageRepairRequest> klass() {
        return StartMetastorageRepairRequest.class;
    }

    @Override
    public StartMetastorageRepairRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(StartMetastorageRepairRequest.class);
    }
}
