package org.apache.ignite.internal.metastorage.dsl;

public interface UpdateStatementBuilder {
    UpdateStatementBuilder update(Update update);

    Update update();

    Statement.UpdateStatement build();
}
