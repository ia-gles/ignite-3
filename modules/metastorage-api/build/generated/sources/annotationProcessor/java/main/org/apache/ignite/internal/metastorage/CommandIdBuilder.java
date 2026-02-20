package org.apache.ignite.internal.metastorage;

import java.util.UUID;

public interface CommandIdBuilder {
    CommandIdBuilder counter(long counter);

    long counter();

    CommandIdBuilder nodeId(UUID nodeId);

    UUID nodeId();

    CommandId build();
}
