package org.apache.ignite.internal.disaster.system.message;

public interface StartMetastorageRepairResponseBuilder {
    StartMetastorageRepairResponseBuilder raftIndex(long raftIndex);

    long raftIndex();

    StartMetastorageRepairResponseBuilder raftTerm(long raftTerm);

    long raftTerm();

    StartMetastorageRepairResponse build();
}
