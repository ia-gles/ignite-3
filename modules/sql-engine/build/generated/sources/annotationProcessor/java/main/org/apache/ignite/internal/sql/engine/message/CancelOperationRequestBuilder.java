package org.apache.ignite.internal.sql.engine.message;

import java.lang.String;

public interface CancelOperationRequestBuilder {
    CancelOperationRequestBuilder operationId(String operationId);

    String operationId();

    CancelOperationRequestBuilder typeId(int typeId);

    int typeId();

    CancelOperationRequest build();
}
