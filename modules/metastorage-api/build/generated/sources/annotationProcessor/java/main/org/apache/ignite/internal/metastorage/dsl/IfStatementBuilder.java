package org.apache.ignite.internal.metastorage.dsl;

public interface IfStatementBuilder {
    IfStatementBuilder iif(Iif iif);

    Iif iif();

    Statement.IfStatement build();
}
