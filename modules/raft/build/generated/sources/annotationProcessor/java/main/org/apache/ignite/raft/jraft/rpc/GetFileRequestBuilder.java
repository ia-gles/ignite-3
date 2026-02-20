package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface GetFileRequestBuilder {
    GetFileRequestBuilder count(long count);

    long count();

    GetFileRequestBuilder filename(String filename);

    String filename();

    GetFileRequestBuilder offset(long offset);

    long offset();

    GetFileRequestBuilder readPartly(boolean readPartly);

    boolean readPartly();

    GetFileRequestBuilder readerId(long readerId);

    long readerId();

    RpcRequests.GetFileRequest build();
}
