package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ValueConditionDeserializer implements MessageDeserializer<SimpleCondition.ValueCondition> {
    private final ValueConditionBuilder msg;

    ValueConditionDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.valueCondition();
    }

    @Override
    public Class<SimpleCondition.ValueCondition> klass() {
        return SimpleCondition.ValueCondition.class;
    }

    @Override
    public SimpleCondition.ValueCondition getMessage() {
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
            case 2: {
                ByteBuffer tmp = reader.readByteBuffer("value");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.value(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SimpleCondition.ValueCondition.class);
    }
}
