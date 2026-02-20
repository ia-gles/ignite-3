package org.apache.ignite.internal.metastorage.dsl;

import java.nio.ByteBuffer;
import org.jetbrains.annotations.Nullable;

public interface OperationBuilder {
    OperationBuilder key(@Nullable ByteBuffer key);

    @Nullable ByteBuffer key();

    OperationBuilder type(OperationType type);

    OperationType type();

    OperationBuilder value(@Nullable ByteBuffer value);

    @Nullable ByteBuffer value();

    Operation build();
}
