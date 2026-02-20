package org.apache.ignite.internal.deployunit.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class DownloadUnitResponseDeserializer implements MessageDeserializer<DownloadUnitResponse> {
    private final DownloadUnitResponseBuilder msg;

    DownloadUnitResponseDeserializer(DeploymentUnitFactory messageFactory) {
        this.msg = messageFactory.downloadUnitResponse();
    }

    @Override
    public Class<DownloadUnitResponse> klass() {
        return DownloadUnitResponse.class;
    }

    @Override
    public DownloadUnitResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("unitContentByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.unitContentByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(DownloadUnitResponse.class);
    }
}
