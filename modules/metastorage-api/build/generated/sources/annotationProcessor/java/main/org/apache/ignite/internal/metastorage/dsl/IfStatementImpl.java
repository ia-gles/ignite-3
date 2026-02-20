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

public class IfStatementImpl implements Statement.IfStatement, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 9;

    @IgniteToStringInclude
    private final Iif iif;

    private IfStatementImpl(Iif iif) {
        this.iif = iif;
    }

    @Override
    public Iif iif() {
        return iif;
    }

    @Override
    public MessageSerializer serializer() {
        return IfStatementSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(IfStatementImpl.class, this);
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
        var otherMessage = (IfStatementImpl)other;
        return Objects.equals(this.iif, otherMessage.iif);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.iif);
        return result;
    }

    @Override
    public IfStatementImpl clone() {
        try {
            return (IfStatementImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static IfStatementBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (iif != null) iif.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (iif != null) iif.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements IfStatementBuilder {
        private Iif iif;

        @Override
        public IfStatementBuilder iif(Iif iif) {
            Objects.requireNonNull(iif, "iif is not marked @Nullable");
            this.iif = iif;
            return this;
        }

        @Override
        public Iif iif() {
            return iif;
        }

        @Override
        public Statement.IfStatement build() {
            return new IfStatementImpl(Objects.requireNonNull(iif, "iif is not marked @Nullable"));
        }
    }
}
