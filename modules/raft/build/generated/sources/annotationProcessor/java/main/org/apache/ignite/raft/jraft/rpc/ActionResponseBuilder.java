package org.apache.ignite.raft.jraft.rpc;

import java.lang.Object;
import org.jetbrains.annotations.Nullable;

public interface ActionResponseBuilder {
    ActionResponseBuilder result(@Nullable Object result);

    @Nullable Object result();

    ActionResponseBuilder resultByteArray(byte @Nullable [] resultByteArray);

    byte @Nullable [] resultByteArray();

    ActionResponse build();
}
