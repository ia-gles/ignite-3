package org.apache.ignite.internal.placementdriver.message;

public class PlacementDriverMessagesFactory {
    public LeaseGrantedMessageBuilder leaseGrantedMessage() {
        return LeaseGrantedMessageImpl.builder();
    }

    public LeaseGrantedMessageResponseBuilder leaseGrantedMessageResponse() {
        return LeaseGrantedMessageResponseImpl.builder();
    }

    public StopLeaseProlongationMessageResponseBuilder stopLeaseProlongationMessageResponse() {
        return StopLeaseProlongationMessageResponseImpl.builder();
    }

    public StopLeaseProlongationMessageBuilder stopLeaseProlongationMessage() {
        return StopLeaseProlongationMessageImpl.builder();
    }
}
