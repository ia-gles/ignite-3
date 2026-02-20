package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.String;

public interface HasDataResponseBuilder {
    HasDataResponseBuilder presenceString(String presenceString);

    String presenceString();

    HasDataResponse build();
}
