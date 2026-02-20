package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface RemovePeerResponseBuilder {
    RemovePeerResponseBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    RemovePeerResponseBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    CliRequests.RemovePeerResponse build();
}
