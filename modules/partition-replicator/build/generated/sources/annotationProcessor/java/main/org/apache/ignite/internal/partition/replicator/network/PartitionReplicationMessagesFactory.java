package org.apache.ignite.internal.partition.replicator.network;

import org.apache.ignite.internal.partition.replicator.network.command.BuildIndexCommandBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.BuildIndexCommandImpl;
import org.apache.ignite.internal.partition.replicator.network.command.BuildIndexCommandV2Builder;
import org.apache.ignite.internal.partition.replicator.network.command.BuildIndexCommandV2Impl;
import org.apache.ignite.internal.partition.replicator.network.command.FinishTxCommandV1Builder;
import org.apache.ignite.internal.partition.replicator.network.command.FinishTxCommandV1Impl;
import org.apache.ignite.internal.partition.replicator.network.command.FinishTxCommandV2Builder;
import org.apache.ignite.internal.partition.replicator.network.command.FinishTxCommandV2Impl;
import org.apache.ignite.internal.partition.replicator.network.command.TimedBinaryRowMessageBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.TimedBinaryRowMessageImpl;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateAllCommandBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateAllCommandImpl;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateAllCommandV2Builder;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateAllCommandV2Impl;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateCommandBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateCommandImpl;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateCommandV2Builder;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateCommandV2Impl;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateMinimumActiveTxBeginTimeCommandBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.UpdateMinimumActiveTxBeginTimeCommandImpl;
import org.apache.ignite.internal.partition.replicator.network.command.WriteIntentSwitchCommandBuilder;
import org.apache.ignite.internal.partition.replicator.network.command.WriteIntentSwitchCommandImpl;
import org.apache.ignite.internal.partition.replicator.network.command.WriteIntentSwitchCommandV2Builder;
import org.apache.ignite.internal.partition.replicator.network.command.WriteIntentSwitchCommandV2Impl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStateMessageBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStateMessageImpl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStatesRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStatesRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStatesResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalPartitionStatesResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateMessageBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateMessageImpl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.disaster.LocalTablePartitionStateResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.message.HasDataRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.message.HasDataRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.message.HasDataResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.message.HasDataResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.PartitionSnapshotMetaBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.PartitionSnapshotMetaImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.ResponseEntryBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.ResponseEntryImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMetaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMetaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMetaResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMetaResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMvDataRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMvDataRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMvDataResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotMvDataResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotTxDataRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotTxDataRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotTxDataResponseBuilder;
import org.apache.ignite.internal.partition.replicator.network.raft.SnapshotTxDataResponseImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessageBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessageImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryTupleMessageBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryTupleMessageImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.BuildIndexReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.BuildIndexReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ChangePeersAndLearnersAsyncReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ChangePeersAndLearnersAsyncReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.GetEstimatedSizeRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.GetEstimatedSizeRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyDirectMultiRowReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyDirectMultiRowReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyDirectSingleRowReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyDirectSingleRowReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyMultiRowPkReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyMultiRowPkReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyScanRetrieveBatchReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlyScanRetrieveBatchReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlySingleRowPkReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadOnlySingleRowPkReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteMultiRowPkReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteMultiRowPkReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteMultiRowReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteMultiRowReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteScanRetrieveBatchReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteScanRetrieveBatchReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSingleRowPkReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSingleRowPkReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSingleRowReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSingleRowReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSwapRowReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ReadWriteSwapRowReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.ScanCloseReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.ScanCloseReplicaRequestImpl;
import org.apache.ignite.internal.partition.replicator.network.replication.UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder;
import org.apache.ignite.internal.partition.replicator.network.replication.UpdateMinimumActiveTxBeginTimeReplicaRequestImpl;

public class PartitionReplicationMessagesFactory {
    public LocalTablePartitionStateRequestBuilder localTablePartitionStateRequest() {
        return LocalTablePartitionStateRequestImpl.builder();
    }

    public LocalPartitionStateMessageBuilder localPartitionStateMessage() {
        return LocalPartitionStateMessageImpl.builder();
    }

    public WriteIntentSwitchCommandBuilder writeIntentSwitchCommand() {
        return WriteIntentSwitchCommandImpl.builder();
    }

    public UpdateAllCommandV2Builder updateAllCommandV2() {
        return UpdateAllCommandV2Impl.builder();
    }

    public PartitionSnapshotMetaBuilder partitionSnapshotMeta() {
        return PartitionSnapshotMetaImpl.builder();
    }

    public HasDataResponseBuilder hasDataResponse() {
        return HasDataResponseImpl.builder();
    }

    public ResponseEntryBuilder responseEntry() {
        return ResponseEntryImpl.builder();
    }

    public ReadWriteMultiRowPkReplicaRequestBuilder readWriteMultiRowPkReplicaRequest() {
        return ReadWriteMultiRowPkReplicaRequestImpl.builder();
    }

    public LocalPartitionStatesResponseBuilder localPartitionStatesResponse() {
        return LocalPartitionStatesResponseImpl.builder();
    }

    public TimedBinaryRowMessageBuilder timedBinaryRowMessage() {
        return TimedBinaryRowMessageImpl.builder();
    }

    public ChangePeersAndLearnersAsyncReplicaRequestBuilder changePeersAndLearnersAsyncReplicaRequest(
            ) {
        return ChangePeersAndLearnersAsyncReplicaRequestImpl.builder();
    }

    public FinishTxCommandV2Builder finishTxCommandV2() {
        return FinishTxCommandV2Impl.builder();
    }

    public BuildIndexCommandBuilder buildIndexCommand() {
        return BuildIndexCommandImpl.builder();
    }

    public FinishTxCommandV1Builder finishTxCommandV1() {
        return FinishTxCommandV1Impl.builder();
    }

    public LocalTablePartitionStateMessageBuilder localTablePartitionStateMessage() {
        return LocalTablePartitionStateMessageImpl.builder();
    }

    public UpdateMinimumActiveTxBeginTimeCommandBuilder updateMinimumActiveTxBeginTimeCommand() {
        return UpdateMinimumActiveTxBeginTimeCommandImpl.builder();
    }

    public SnapshotTxDataRequestBuilder snapshotTxDataRequest() {
        return SnapshotTxDataRequestImpl.builder();
    }

    public ReadWriteScanRetrieveBatchReplicaRequestBuilder readWriteScanRetrieveBatchReplicaRequest(
            ) {
        return ReadWriteScanRetrieveBatchReplicaRequestImpl.builder();
    }

    public LocalPartitionStatesRequestBuilder localPartitionStatesRequest() {
        return LocalPartitionStatesRequestImpl.builder();
    }

    public WriteIntentSwitchCommandV2Builder writeIntentSwitchCommandV2() {
        return WriteIntentSwitchCommandV2Impl.builder();
    }

    public LocalTablePartitionStateResponseBuilder localTablePartitionStateResponse() {
        return LocalTablePartitionStateResponseImpl.builder();
    }

    public UpdateCommandV2Builder updateCommandV2() {
        return UpdateCommandV2Impl.builder();
    }

    public BinaryRowMessageBuilder binaryRowMessage() {
        return BinaryRowMessageImpl.builder();
    }

    public SnapshotMvDataRequestBuilder snapshotMvDataRequest() {
        return SnapshotMvDataRequestImpl.builder();
    }

    public ReadWriteSwapRowReplicaRequestBuilder readWriteSwapRowReplicaRequest() {
        return ReadWriteSwapRowReplicaRequestImpl.builder();
    }

    public ReadWriteSingleRowPkReplicaRequestBuilder readWriteSingleRowPkReplicaRequest() {
        return ReadWriteSingleRowPkReplicaRequestImpl.builder();
    }

    public ReadOnlyDirectSingleRowReplicaRequestBuilder readOnlyDirectSingleRowReplicaRequest() {
        return ReadOnlyDirectSingleRowReplicaRequestImpl.builder();
    }

    public BinaryTupleMessageBuilder binaryTupleMessage() {
        return BinaryTupleMessageImpl.builder();
    }

    public ReadWriteMultiRowReplicaRequestBuilder readWriteMultiRowReplicaRequest() {
        return ReadWriteMultiRowReplicaRequestImpl.builder();
    }

    public BuildIndexReplicaRequestBuilder buildIndexReplicaRequest() {
        return BuildIndexReplicaRequestImpl.builder();
    }

    public ScanCloseReplicaRequestBuilder scanCloseReplicaRequest() {
        return ScanCloseReplicaRequestImpl.builder();
    }

    public ReadOnlyScanRetrieveBatchReplicaRequestBuilder readOnlyScanRetrieveBatchReplicaRequest(
            ) {
        return ReadOnlyScanRetrieveBatchReplicaRequestImpl.builder();
    }

    public ReadOnlyMultiRowPkReplicaRequestBuilder readOnlyMultiRowPkReplicaRequest() {
        return ReadOnlyMultiRowPkReplicaRequestImpl.builder();
    }

    public SnapshotMetaRequestBuilder snapshotMetaRequest() {
        return SnapshotMetaRequestImpl.builder();
    }

    public ReadOnlySingleRowPkReplicaRequestBuilder readOnlySingleRowPkReplicaRequest() {
        return ReadOnlySingleRowPkReplicaRequestImpl.builder();
    }

    public UpdateCommandBuilder updateCommand() {
        return UpdateCommandImpl.builder();
    }

    public SnapshotMetaResponseBuilder snapshotMetaResponse() {
        return SnapshotMetaResponseImpl.builder();
    }

    public ReadWriteSingleRowReplicaRequestBuilder readWriteSingleRowReplicaRequest() {
        return ReadWriteSingleRowReplicaRequestImpl.builder();
    }

    public SnapshotTxDataResponseBuilder snapshotTxDataResponse() {
        return SnapshotTxDataResponseImpl.builder();
    }

    public HasDataRequestBuilder hasDataRequest() {
        return HasDataRequestImpl.builder();
    }

    public ReadOnlyDirectMultiRowReplicaRequestBuilder readOnlyDirectMultiRowReplicaRequest() {
        return ReadOnlyDirectMultiRowReplicaRequestImpl.builder();
    }

    public SnapshotMvDataResponseBuilder snapshotMvDataResponse() {
        return SnapshotMvDataResponseImpl.builder();
    }

    public GetEstimatedSizeRequestBuilder getEstimatedSizeRequest() {
        return GetEstimatedSizeRequestImpl.builder();
    }

    public BuildIndexCommandV2Builder buildIndexCommandV2() {
        return BuildIndexCommandV2Impl.builder();
    }

    public UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder updateMinimumActiveTxBeginTimeReplicaRequest(
            ) {
        return UpdateMinimumActiveTxBeginTimeReplicaRequestImpl.builder();
    }

    public UpdateAllCommandBuilder updateAllCommand() {
        return UpdateAllCommandImpl.builder();
    }
}
