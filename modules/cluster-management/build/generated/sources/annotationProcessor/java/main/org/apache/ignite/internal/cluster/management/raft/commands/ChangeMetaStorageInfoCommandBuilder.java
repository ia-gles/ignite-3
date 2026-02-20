package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Long;
import java.lang.String;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

public interface ChangeMetaStorageInfoCommandBuilder {
    ChangeMetaStorageInfoCommandBuilder metaStorageNodes(Set<String> metaStorageNodes);

    Set<String> metaStorageNodes();

    ChangeMetaStorageInfoCommandBuilder metastorageRepairingConfigIndex(
            @Nullable Long metastorageRepairingConfigIndex);

    @Nullable Long metastorageRepairingConfigIndex();

    ChangeMetaStorageInfoCommand build();
}
