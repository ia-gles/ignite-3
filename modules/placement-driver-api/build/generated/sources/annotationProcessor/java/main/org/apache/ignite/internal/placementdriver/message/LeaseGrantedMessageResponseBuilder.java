package org.apache.ignite.internal.placementdriver.message;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface LeaseGrantedMessageResponseBuilder {
    LeaseGrantedMessageResponseBuilder accepted(boolean accepted);

    boolean accepted();

    LeaseGrantedMessageResponseBuilder redirectProposal(@Nullable String redirectProposal);

    @Nullable String redirectProposal();

    LeaseGrantedMessageResponse build();
}
