package org.apache.ignite.internal.network.message;

import org.apache.ignite.internal.network.NetworkMessage;

public interface InvokeRequestBuilder {
    InvokeRequestBuilder correlationId(long correlationId);

    long correlationId();

    InvokeRequestBuilder message(NetworkMessage message);

    NetworkMessage message();

    InvokeRequest build();
}
