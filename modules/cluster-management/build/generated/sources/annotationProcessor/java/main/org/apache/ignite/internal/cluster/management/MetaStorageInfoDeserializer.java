package org.apache.ignite.internal.cluster.management;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.util.Set;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class MetaStorageInfoDeserializer implements MessageDeserializer<MetaStorageInfo> {
    private final MetaStorageInfoBuilder msg;

    MetaStorageInfoDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.metaStorageInfo();
    }

    @Override
    public Class<MetaStorageInfo> klass() {
        return MetaStorageInfo.class;
    }

    @Override
    public MetaStorageInfo getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Set<String> tmp = reader.readSet("metaStorageNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metaStorageNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Long tmp = reader.readBoxedLong("metastorageRepairingConfigIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metastorageRepairingConfigIndex(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(MetaStorageInfo.class);
    }
}
