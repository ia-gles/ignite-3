package org.apache.ignite.internal.metastorage.dsl;

import java.nio.ByteBuffer;

public interface ValueConditionBuilder {
    ValueConditionBuilder key(ByteBuffer key);

    ByteBuffer key();

    ValueConditionBuilder type(ConditionType type);

    ConditionType type();

    ValueConditionBuilder value(ByteBuffer value);

    ByteBuffer value();

    SimpleCondition.ValueCondition build();
}
