package org.apache.ignite.internal.cluster.management;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MetaStorageInfoSerializer implements MessageSerializer<MetaStorageInfo> {
    public static final MetaStorageInfoSerializer INSTANCE;

    static {
        INSTANCE = new MetaStorageInfoSerializer();
    }

    private MetaStorageInfoSerializer() {
    }

    @Override
    public boolean writeMessage(MetaStorageInfo msg, MessageWriter writer) throws
            MessageMappingException {
        MetaStorageInfoImpl message = (MetaStorageInfoImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("metaStorageNodes", message.metaStorageNodes(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoxedLong("metastorageRepairingConfigIndex", message.metastorageRepairingConfigIndex());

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
