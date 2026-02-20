package org.apache.ignite.internal.tx.message;

import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.tx.TxState;
import org.jetbrains.annotations.Nullable;

public interface TxMetaMessageBuilder {
    TxMetaMessageBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxMetaMessageBuilder enlistedPartitions(List<EnlistedPartitionGroupMessage> enlistedPartitions);

    List<EnlistedPartitionGroupMessage> enlistedPartitions();

    TxMetaMessageBuilder txState(TxState txState);

    TxState txState();

    TxMetaMessage build();
}
