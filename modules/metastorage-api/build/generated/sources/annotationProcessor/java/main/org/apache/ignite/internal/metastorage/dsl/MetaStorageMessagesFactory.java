package org.apache.ignite.internal.metastorage.dsl;

import org.apache.ignite.internal.metastorage.CommandIdBuilder;
import org.apache.ignite.internal.metastorage.CommandIdImpl;

public class MetaStorageMessagesFactory {
    public IfStatementBuilder ifStatement() {
        return IfStatementImpl.builder();
    }

    public CompoundConditionBuilder compoundCondition() {
        return CompoundConditionImpl.builder();
    }

    public CommandIdBuilder commandId() {
        return CommandIdImpl.builder();
    }

    public ValueConditionBuilder valueCondition() {
        return ValueConditionImpl.builder();
    }

    public OperationBuilder operation() {
        return OperationImpl.builder();
    }

    public IifBuilder iif() {
        return IifImpl.builder();
    }

    public SimpleConditionBuilder simpleCondition() {
        return SimpleConditionImpl.builder();
    }

    public RevisionConditionBuilder revisionCondition() {
        return RevisionConditionImpl.builder();
    }

    public UpdateStatementBuilder updateStatement() {
        return UpdateStatementImpl.builder();
    }

    public StatementResultBuilder statementResult() {
        return StatementResultImpl.builder();
    }

    public UpdateBuilder update() {
        return UpdateImpl.builder();
    }
}
