package org.apache.ignite.internal.disaster.system.message;

public class SystemDisasterRecoveryMessagesFactory {
    public BecomeMetastorageLeaderMessageBuilder becomeMetastorageLeaderMessage() {
        return BecomeMetastorageLeaderMessageImpl.builder();
    }

    public StartMetastorageRepairResponseBuilder startMetastorageRepairResponse() {
        return StartMetastorageRepairResponseImpl.builder();
    }

    public ResetClusterMessageBuilder resetClusterMessage() {
        return ResetClusterMessageImpl.builder();
    }

    public StartMetastorageRepairRequestBuilder startMetastorageRepairRequest() {
        return StartMetastorageRepairRequestImpl.builder();
    }
}
