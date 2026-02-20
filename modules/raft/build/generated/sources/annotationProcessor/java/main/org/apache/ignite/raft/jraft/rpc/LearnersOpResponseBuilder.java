package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface LearnersOpResponseBuilder {
    LearnersOpResponseBuilder newLearnersList(Collection<String> newLearnersList);

    Collection<String> newLearnersList();

    LearnersOpResponseBuilder oldLearnersList(@Nullable Collection<String> oldLearnersList);

    @Nullable Collection<String> oldLearnersList();

    CliRequests.LearnersOpResponse build();
}
