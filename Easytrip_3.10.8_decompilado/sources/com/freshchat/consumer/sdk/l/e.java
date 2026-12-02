package com.freshchat.consumer.sdk.l;

import com.freshchat.consumer.sdk.beans.reqres.AgentAvailabilityResponse;

/* loaded from: classes3.dex */
class e implements Runnable {
    final /* synthetic */ AgentAvailabilityResponse pA;
    final /* synthetic */ d pB;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar, AgentAvailabilityResponse agentAvailabilityResponse) {
        this.pB = dVar;
        this.pA = agentAvailabilityResponse;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.pB.py.a(this.pA);
    }
}
