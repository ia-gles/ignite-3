package org.apache.ignite.internal.partition.replicator.network.command;

import java.util.List;
import java.util.UUID;

public interface BuildIndexCommandV2Builder {
    BuildIndexCommandV2Builder finish(boolean finish);

    boolean finish();

    BuildIndexCommandV2Builder indexId(int indexId);

    int indexId();

    BuildIndexCommandV2Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    BuildIndexCommandV2Builder rowIds(List<UUID> rowIds);

    List<UUID> rowIds();

    BuildIndexCommandV2Builder tableId(int tableId);

    int tableId();

    BuildIndexCommandV2 build();
}
