package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.apache.ignite.internal.raft.ReadCommand;

public interface ReadActionRequestBuilder {
    ReadActionRequestBuilder command(ReadCommand command);

    ReadCommand command();

    ReadActionRequestBuilder groupId(String groupId);

    String groupId();

    ReadActionRequestBuilder readOnlySafe(boolean readOnlySafe);

    boolean readOnlySafe();

    ReadActionRequest build();
}
