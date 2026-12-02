package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.al;

/* loaded from: classes3.dex */
public class o extends a<com.freshchat.consumer.sdk.service.e.p, com.freshchat.consumer.sdk.service.e.k> {
    protected boolean a(com.freshchat.consumer.sdk.service.e.p pVar) {
        if (!com.freshchat.consumer.sdk.j.w.ay(getContext())) {
            return false;
        }
        if (dw().bl()) {
            return true;
        }
        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", com.freshchat.consumer.sdk.b.c.USER_NOT_REGISTERED_HEARTBEAT_NOT_SENT.toString());
        return false;
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.p pVar) {
        boolean z = false;
        try {
            Context context = getContext();
            if (a(pVar) && al.aS(context)) {
                z = new com.freshchat.consumer.sdk.e.a(context).cW();
            }
        } catch (DeletedException | Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", z ? "Registered user heartbeat." : com.freshchat.consumer.sdk.b.c.USER_HEARTBEAT_NOT_SENT.toString());
        return new com.freshchat.consumer.sdk.service.e.h(true);
    }
}
