package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class RevisionConditionSerializer implements MessageSerializer<SimpleCondition.RevisionCondition> {
    public static final RevisionConditionSerializer INSTANCE;

    static {
        INSTANCE = new RevisionConditionSerializer();
    }

    private RevisionConditionSerializer() {
    }

    @Override
    public boolean writeMessage(SimpleCondition.RevisionCondition msg, MessageWriter writer) throws
            MessageMappingException {
        RevisionConditionImpl message = (RevisionConditionImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("key", message.key());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("revision", message.revision());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                int idShifted = message.type() == null ? 0 : message.type().id() + 1;
                        boolean written = writer.writeInt("type", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
