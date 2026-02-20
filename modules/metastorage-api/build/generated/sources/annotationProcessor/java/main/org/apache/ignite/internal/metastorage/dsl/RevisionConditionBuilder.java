package org.apache.ignite.internal.metastorage.dsl;

import java.nio.ByteBuffer;

public interface RevisionConditionBuilder {
    RevisionConditionBuilder key(ByteBuffer key);

    ByteBuffer key();

    RevisionConditionBuilder revision(long revision);

    long revision();

    RevisionConditionBuilder type(ConditionType type);

    ConditionType type();

    SimpleCondition.RevisionCondition build();
}
