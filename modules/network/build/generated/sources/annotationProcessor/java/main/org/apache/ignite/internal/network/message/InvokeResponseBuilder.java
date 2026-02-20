package org.apache.ignite.internal.network.message;

import org.apache.ignite.internal.network.NetworkMessage;

public interface InvokeResponseBuilder {
    InvokeResponseBuilder correlationId(long correlationId);

    long correlationId();

    InvokeResponseBuilder message(NetworkMessage message);

    NetworkMessage message();

    InvokeResponse build();
}
