package org.apache.ignite.internal.metastorage.dsl;

import java.util.List;

public interface UpdateBuilder {
    UpdateBuilder operations(List<Operation> operations);

    List<Operation> operations();

    UpdateBuilder result(StatementResult result);

    StatementResult result();

    Update build();
}
