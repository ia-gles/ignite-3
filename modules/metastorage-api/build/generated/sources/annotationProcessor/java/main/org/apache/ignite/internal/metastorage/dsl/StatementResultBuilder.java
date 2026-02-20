package org.apache.ignite.internal.metastorage.dsl;

import java.nio.ByteBuffer;

public interface StatementResultBuilder {
    StatementResultBuilder result(ByteBuffer result);

    ByteBuffer result();

    StatementResult build();
}
