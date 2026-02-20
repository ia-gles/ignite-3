package org.apache.ignite.internal.metastorage.command;

public interface GetChecksumCommandBuilder {
    GetChecksumCommandBuilder revision(long revision);

    long revision();

    GetChecksumCommand build();
}
