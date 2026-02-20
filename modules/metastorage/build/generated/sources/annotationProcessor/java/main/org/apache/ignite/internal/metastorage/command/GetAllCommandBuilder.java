package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import java.util.List;

public interface GetAllCommandBuilder {
    GetAllCommandBuilder keys(List<ByteBuffer> keys);

    List<ByteBuffer> keys();

    GetAllCommandBuilder revision(long revision);

    long revision();

    GetAllCommand build();
}
