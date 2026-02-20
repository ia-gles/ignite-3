package org.apache.ignite.internal.partition.replicator.network.command;

import java.util.List;
import java.util.UUID;

public interface BuildIndexCommandBuilder {
    BuildIndexCommandBuilder finish(boolean finish);

    boolean finish();

    BuildIndexCommandBuilder indexId(int indexId);

    int indexId();

    BuildIndexCommandBuilder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    BuildIndexCommandBuilder rowIds(List<UUID> rowIds);

    List<UUID> rowIds();

    BuildIndexCommand build();
}
