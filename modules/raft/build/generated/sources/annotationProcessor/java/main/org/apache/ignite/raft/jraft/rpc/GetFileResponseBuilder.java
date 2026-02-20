package org.apache.ignite.raft.jraft.rpc;

import java.nio.ByteBuffer;

public interface GetFileResponseBuilder {
    GetFileResponseBuilder data(ByteBuffer data);

    ByteBuffer data();

    GetFileResponseBuilder eof(boolean eof);

    boolean eof();

    GetFileResponseBuilder readSize(long readSize);

    long readSize();

    RpcRequests.GetFileResponse build();
}
