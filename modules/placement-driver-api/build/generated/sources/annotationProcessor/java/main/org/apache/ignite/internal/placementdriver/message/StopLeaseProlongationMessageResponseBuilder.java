package org.apache.ignite.internal.placementdriver.message;

public interface StopLeaseProlongationMessageResponseBuilder {
    StopLeaseProlongationMessageResponseBuilder deniedLeaseExpirationTimeLong(
            long deniedLeaseExpirationTimeLong);

    long deniedLeaseExpirationTimeLong();

    StopLeaseProlongationMessageResponse build();
}
