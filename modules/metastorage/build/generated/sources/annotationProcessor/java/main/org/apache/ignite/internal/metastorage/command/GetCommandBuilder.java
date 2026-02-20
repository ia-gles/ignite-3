package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;

public interface GetCommandBuilder {
    GetCommandBuilder key(ByteBuffer key);

    ByteBuffer key();

    GetCommandBuilder revision(long revision);

    long revision();

    GetCommand build();
}
