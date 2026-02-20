package org.apache.ignite.internal.disaster.system.message;

import java.lang.String;
import java.util.Set;

public interface BecomeMetastorageLeaderMessageBuilder {
    BecomeMetastorageLeaderMessageBuilder targetVotingSet(Set<String> targetVotingSet);

    Set<String> targetVotingSet();

    BecomeMetastorageLeaderMessageBuilder termBeforeChange(long termBeforeChange);

    long termBeforeChange();

    BecomeMetastorageLeaderMessage build();
}
