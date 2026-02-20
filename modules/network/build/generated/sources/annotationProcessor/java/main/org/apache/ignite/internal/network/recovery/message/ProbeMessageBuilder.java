package org.apache.ignite.internal.network.recovery.message;

public interface ProbeMessageBuilder {
    ProbeMessageBuilder dummy(byte dummy);

    byte dummy();

    ProbeMessage build();
}
