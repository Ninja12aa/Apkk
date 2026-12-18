package com.twilio.voice;

/* loaded from: classes3.dex */
public interface MessageListener {
    void onCallInvite(CallInvite callInvite);

    void onCancelledCallInvite(CancelledCallInvite cancelledCallInvite, CallException callException);
}
