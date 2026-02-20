package org.apache.ignite.internal.metastorage.command;

import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Condition;
import org.apache.ignite.internal.metastorage.dsl.Operation;
import org.jetbrains.annotations.Nullable;

public interface InvokeCommandBuilder {
    InvokeCommandBuilder condition(Condition condition);

    Condition condition();

    InvokeCommandBuilder failure(List<Operation> failure);

    List<Operation> failure();

    InvokeCommandBuilder id(CommandId id);

    CommandId id();

    InvokeCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    InvokeCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    InvokeCommandBuilder success(List<Operation> success);

    List<Operation> success();

    InvokeCommand build();
}
