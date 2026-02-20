package org.apache.ignite.internal.lowwatermark.message;

public class LowWatermarkMessagesFactory {
    public GetLowWatermarkResponseBuilder getLowWatermarkResponse() {
        return GetLowWatermarkResponseImpl.builder();
    }

    public GetLowWatermarkRequestBuilder getLowWatermarkRequest() {
        return GetLowWatermarkRequestImpl.builder();
    }
}
