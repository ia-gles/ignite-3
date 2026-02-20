package org.apache.ignite.raft.jraft.entity;

import java.lang.String;

public interface StablePBMetaBuilder {
    StablePBMetaBuilder term(long term);

    long term();

    StablePBMetaBuilder votedFor(String votedFor);

    String votedFor();

    LocalStorageOutter.StablePBMeta build();
}
