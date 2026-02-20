package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface AddPeerResponseBuilder {
    AddPeerResponseBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    AddPeerResponseBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    CliRequests.AddPeerResponse build();
}
