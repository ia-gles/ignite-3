package org.apache.ignite.internal.tx.message;

import java.util.Set;
import java.util.UUID;

public interface VacuumTxStatesCommandBuilder {
    VacuumTxStatesCommandBuilder txIds(Set<UUID> txIds);

    Set<UUID> txIds();

    VacuumTxStatesCommand build();
}
