package org.apache.ignite.internal.deployunit.message;

import java.lang.String;

public interface DownloadUnitRequestBuilder {
    DownloadUnitRequestBuilder id(String id);

    String id();

    DownloadUnitRequestBuilder version(String version);

    String version();

    DownloadUnitRequest build();
}
