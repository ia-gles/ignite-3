package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class RevisionConditionDeserializer implements MessageDeserializer<SimpleCondition.RevisionCondition> {
    private final RevisionConditionBuilder msg;

    RevisionConditionDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.revisionCondition();
    }

    @Override
    public Class<SimpleCondition.RevisionCondition> klass() {
        return SimpleCondition.RevisionCondition.class;
    }

    @Override
    public SimpleCondition.RevisionCondition getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ByteBuffer tmp = reader.readByteBuffer("key");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.key(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("revision");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.revision(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                int shiftedId = reader.readInt("type");

                if (!reader.isLastRead()) {
                    return false;
                }

                ConditionType tmp = shiftedId == 0 ? null : ConditionType.fromId(shiftedId - 1);

                msg.type(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SimpleCondition.RevisionCondition.class);
    }
}
