package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface CancelInitMessageBuilder {
    CancelInitMessageBuilder reason(@Nullable String reason);

    @Nullable String reason();

    CancelInitMessage build();
}
