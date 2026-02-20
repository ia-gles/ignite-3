package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class RequestVoteRequestDeserializer implements MessageDeserializer<RpcRequests.RequestVoteRequest> {
    private final RequestVoteRequestBuilder msg;

    RequestVoteRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.requestVoteRequest();
    }

    @Override
    public Class<RpcRequests.RequestVoteRequest> klass() {
        return RpcRequests.RequestVoteRequest.class;
    }

    @Override
    public RpcRequests.RequestVoteRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("lastLogIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lastLogIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("lastLogTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lastLogTerm(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                boolean tmp = reader.readBoolean("preVote");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.preVote(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                String tmp = reader.readString("serverId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.RequestVoteRequest.class);
    }
}
