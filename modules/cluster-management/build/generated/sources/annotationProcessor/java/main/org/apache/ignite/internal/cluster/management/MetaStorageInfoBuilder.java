package org.apache.ignite.internal.cluster.management;

import java.lang.Long;
import java.lang.String;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

public interface MetaStorageInfoBuilder {
    MetaStorageInfoBuilder metaStorageNodes(Set<String> metaStorageNodes);

    Set<String> metaStorageNodes();

    MetaStorageInfoBuilder metastorageRepairingConfigIndex(
            @Nullable Long metastorageRepairingConfigIndex);

    @Nullable Long metastorageRepairingConfigIndex();

    MetaStorageInfo build();
}
