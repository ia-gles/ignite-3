package org.apache.ignite.internal.metastorage.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Iif;
import org.jetbrains.annotations.Nullable;

public interface MultiInvokeCommandBuilder {
    MultiInvokeCommandBuilder id(CommandId id);

    CommandId id();

    MultiInvokeCommandBuilder iif(Iif iif);

    Iif iif();

    MultiInvokeCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    MultiInvokeCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    MultiInvokeCommand build();
}
