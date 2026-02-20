package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class SimpleConditionDeserializer implements MessageDeserializer<SimpleCondition> {
    private final SimpleConditionBuilder msg;

    SimpleConditionDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.simpleCondition();
    }

    @Override
    public Class<SimpleCondition> klass() {
        return SimpleCondition.class;
    }

    @Override
    public SimpleCondition getMessage() {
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

        return reader.afterMessageRead(SimpleCondition.class);
    }
}
