package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.apache.ignite.internal.raft.WriteCommand;
import org.jetbrains.annotations.Nullable;

public interface WriteActionRequestBuilder {
    WriteActionRequestBuilder command(byte[] command);

    byte[] command();

    WriteActionRequestBuilder deserializedCommand(@Nullable WriteCommand deserializedCommand);

    @Nullable WriteCommand deserializedCommand();

    WriteActionRequestBuilder groupId(String groupId);

    String groupId();

    WriteActionRequest build();
}
