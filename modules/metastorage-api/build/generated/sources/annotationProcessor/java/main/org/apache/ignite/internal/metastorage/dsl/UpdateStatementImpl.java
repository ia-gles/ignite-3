package org.apache.ignite.internal.metastorage.dsl;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class UpdateStatementImpl implements Statement.UpdateStatement, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final Update update;

    private UpdateStatementImpl(Update update) {
        this.update = update;
    }

    @Override
    public Update update() {
        return update;
    }

    @Override
    public MessageSerializer serializer() {
        return UpdateStatementSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(UpdateStatementImpl.class, this);
    }

    @Override
    public short messageType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        var otherMessage = (UpdateStatementImpl)other;
        return Objects.equals(this.update, otherMessage.update);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.update);
        return result;
    }

    @Override
    public UpdateStatementImpl clone() {
        try {
            return (UpdateStatementImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static UpdateStatementBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (update != null) update.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (update != null) update.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements UpdateStatementBuilder {
        private Update update;

        @Override
        public UpdateStatementBuilder update(Update update) {
            Objects.requireNonNull(update, "update is not marked @Nullable");
            this.update = update;
            return this;
        }

        @Override
        public Update update() {
            return update;
        }

        @Override
        public Statement.UpdateStatement build() {
            return new UpdateStatementImpl(Objects.requireNonNull(update, "update is not marked @Nullable"));
        }
    }
}
