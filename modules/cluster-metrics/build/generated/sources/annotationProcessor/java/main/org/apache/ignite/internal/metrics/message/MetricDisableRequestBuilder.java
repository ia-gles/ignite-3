package org.apache.ignite.internal.metrics.message;

import java.lang.String;

public interface MetricDisableRequestBuilder {
    MetricDisableRequestBuilder sourceName(String sourceName);

    String sourceName();

    MetricDisableRequest build();
}
