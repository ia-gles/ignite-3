package org.apache.ignite.internal.sql.engine.message;

public class SqlQueryMessagesFactory {
    public QueryStartResponseBuilder queryStartResponse() {
        return QueryStartResponseImpl.builder();
    }

    public CancelOperationRequestBuilder cancelOperationRequest() {
        return CancelOperationRequestImpl.builder();
    }

    public ErrorMessageBuilder errorMessage() {
        return ErrorMessageImpl.builder();
    }

    public QueryCloseMessageBuilder queryCloseMessage() {
        return QueryCloseMessageImpl.builder();
    }

    public CancelOperationResponseBuilder cancelOperationResponse() {
        return CancelOperationResponseImpl.builder();
    }

    public QueryStartRequestBuilder queryStartRequest() {
        return QueryStartRequestImpl.builder();
    }

    public QueryBatchRequestMessageBuilder queryBatchRequestMessage() {
        return QueryBatchRequestMessageImpl.builder();
    }

    public QueryBatchMessageBuilder queryBatchMessage() {
        return QueryBatchMessageImpl.builder();
    }
}
