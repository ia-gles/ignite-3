package org.apache.ignite.internal.deployunit.message;

public class DeploymentUnitFactory {
    public StopDeployResponseBuilder stopDeployResponse() {
        return StopDeployResponseImpl.builder();
    }

    public DownloadUnitRequestBuilder downloadUnitRequest() {
        return DownloadUnitRequestImpl.builder();
    }

    public DownloadUnitResponseBuilder downloadUnitResponse() {
        return DownloadUnitResponseImpl.builder();
    }

    public StopDeployRequestBuilder stopDeployRequest() {
        return StopDeployRequestImpl.builder();
    }
}
