package org.apache.ignite.internal.metrics.message;

import java.lang.String;

public interface MetricEnableRequestBuilder {
    MetricEnableRequestBuilder sourceName(String sourceName);

    String sourceName();

    MetricEnableRequest build();
}
