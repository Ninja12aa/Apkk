package com.freshchat.consumer.sdk.l;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.reqres.AgentAvailabilityResponse;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.ch;
import com.freshchat.consumer.sdk.j.q;
import com.freshchat.consumer.sdk.l.c;
import java.util.TimeZone;

/* loaded from: classes3.dex */
class d implements Runnable {
    final /* synthetic */ Context iI;
    final /* synthetic */ String px;
    final /* synthetic */ c.a py;
    final /* synthetic */ c pz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, Context context, String str, c.a aVar) {
        this.pz = cVar;
        this.iI = context;
        this.px = str;
        this.py = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AgentAvailabilityResponse bp = new com.freshchat.consumer.sdk.e.a(this.iI).bp(this.px);
            bp.setProcessedCalendarDataMap(ch.a(TimeZone.getDefault(), bp));
            this.pz.a(new e(this, bp));
        } catch (DeletedException | Exception e) {
            q.a(e);
            this.pz.a(new f(this));
        }
    }
}
