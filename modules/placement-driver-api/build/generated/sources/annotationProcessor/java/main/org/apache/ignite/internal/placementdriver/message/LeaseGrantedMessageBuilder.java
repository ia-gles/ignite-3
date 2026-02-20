package org.apache.ignite.internal.placementdriver.message;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.ReplicationGroupId;

public interface LeaseGrantedMessageBuilder {
    LeaseGrantedMessageBuilder force(boolean force);

    boolean force();

    LeaseGrantedMessageBuilder groupId(ReplicationGroupId groupId);

    ReplicationGroupId groupId();

    LeaseGrantedMessageBuilder leaseExpirationTime(HybridTimestamp leaseExpirationTime);

    HybridTimestamp leaseExpirationTime();

    LeaseGrantedMessageBuilder leaseStartTime(HybridTimestamp leaseStartTime);

    HybridTimestamp leaseStartTime();

    LeaseGrantedMessageBuilder groupIdByteArray(byte[] groupIdByteArray);

    byte[] groupIdByteArray();

    LeaseGrantedMessage build();
}
