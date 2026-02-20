package org.apache.ignite.internal.deployunit.message;

import org.apache.ignite.internal.deployunit.UnitContent;

public interface DownloadUnitResponseBuilder {
    DownloadUnitResponseBuilder unitContent(UnitContent unitContent);

    UnitContent unitContent();

    DownloadUnitResponseBuilder unitContentByteArray(byte[] unitContentByteArray);

    byte[] unitContentByteArray();

    DownloadUnitResponse build();
}
