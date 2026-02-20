package org.apache.ignite.raft.jraft.rpc;

import org.apache.ignite.raft.jraft.rpc.impl.SMThrowable;

public interface SMErrorResponseBuilder {
    SMErrorResponseBuilder error(SMThrowable error);

    SMThrowable error();

    SMErrorResponseBuilder errorByteArray(byte[] errorByteArray);

    byte[] errorByteArray();

    RpcRequests.SMErrorResponse build();
}
