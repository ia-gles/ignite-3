package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface ResetPeerRequestBuilder {
    ResetPeerRequestBuilder groupId(String groupId);

    String groupId();

    ResetPeerRequestBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    ResetPeerRequestBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    ResetPeerRequestBuilder peerId(String peerId);

    String peerId();

    CliRequests.ResetPeerRequest build();
}
