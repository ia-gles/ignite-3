package org.apache.ignite.internal.metastorage.dsl;

import java.nio.ByteBuffer;

public interface SimpleConditionBuilder {
    SimpleConditionBuilder key(ByteBuffer key);

    ByteBuffer key();

    SimpleConditionBuilder type(ConditionType type);

    ConditionType type();

    SimpleCondition build();
}
