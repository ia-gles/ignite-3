package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface InitErrorMessageBuilder {
    InitErrorMessageBuilder cause(@Nullable String cause);

    @Nullable String cause();

    InitErrorMessageBuilder shouldCancel(boolean shouldCancel);

    boolean shouldCancel();

    InitErrorMessage build();
}
