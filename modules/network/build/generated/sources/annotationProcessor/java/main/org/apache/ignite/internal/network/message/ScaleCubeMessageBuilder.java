package org.apache.ignite.internal.network.message;

import java.lang.Object;
import java.lang.String;
import java.util.Map;
import org.apache.ignite.internal.network.NetworkMessage;
import org.jetbrains.annotations.Nullable;

public interface ScaleCubeMessageBuilder {
    ScaleCubeMessageBuilder data(@Nullable Object data);

    @Nullable Object data();

    ScaleCubeMessageBuilder headers(Map<String, String> headers);

    Map<String, String> headers();

    ScaleCubeMessageBuilder message(@Nullable NetworkMessage message);

    @Nullable NetworkMessage message();

    ScaleCubeMessageBuilder dataByteArray(byte @Nullable [] dataByteArray);

    byte @Nullable [] dataByteArray();

    ScaleCubeMessage build();
}
