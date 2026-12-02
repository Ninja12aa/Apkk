package com.freshchat.consumer.sdk.k;

import com.freshchat.consumer.sdk.beans.reqres.AgentAvailabilityResponse;
import com.freshchat.consumer.sdk.l.c;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class s implements c.a {
    final /* synthetic */ com.freshchat.consumer.sdk.service.c rw;
    final /* synthetic */ r rx;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(r rVar, com.freshchat.consumer.sdk.service.c cVar) {
        this.rx = rVar;
        this.rw = cVar;
    }

    @Override // com.freshchat.consumer.sdk.l.c.a
    public void a(AgentAvailabilityResponse agentAvailabilityResponse) {
        List jq;
        this.rx.ru = agentAvailabilityResponse;
        r rVar = this.rx;
        jq = rVar.jq();
        rVar.rv = jq;
        this.rx.b(this.rw);
    }

    @Override // com.freshchat.consumer.sdk.l.c.a
    public void hU() {
        this.rx.c(this.rw);
    }
}
