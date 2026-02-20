package org.apache.ignite.internal.tx.message;

import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;

public interface TxStateCoordinatorRequestBuilder {
    TxStateCoordinatorRequestBuilder readTimestamp(HybridTimestamp readTimestamp);

    HybridTimestamp readTimestamp();

    TxStateCoordinatorRequestBuilder txId(UUID txId);

    UUID txId();

    TxStateCoordinatorRequest build();
}
