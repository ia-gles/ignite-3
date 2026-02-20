package org.apache.ignite.internal.lowwatermark.message;

public interface GetLowWatermarkResponseBuilder {
    GetLowWatermarkResponseBuilder lowWatermark(long lowWatermark);

    long lowWatermark();

    GetLowWatermarkResponse build();
}
