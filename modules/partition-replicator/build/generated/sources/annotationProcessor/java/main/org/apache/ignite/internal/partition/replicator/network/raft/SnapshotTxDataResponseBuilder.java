package org.apache.ignite.internal.partition.replicator.network.raft;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.tx.message.TxMetaMessage;

public interface SnapshotTxDataResponseBuilder {
    SnapshotTxDataResponseBuilder finish(boolean finish);

    boolean finish();

    SnapshotTxDataResponseBuilder txIds(List<UUID> txIds);

    List<UUID> txIds();

    SnapshotTxDataResponseBuilder txMeta(List<TxMetaMessage> txMeta);

    List<TxMetaMessage> txMeta();

    SnapshotTxDataResponse build();
}
