package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.al;

/* loaded from: classes3.dex */
public class aa extends a<com.freshchat.consumer.sdk.service.e.ad, com.freshchat.consumer.sdk.service.e.k> {
    private void c(com.freshchat.consumer.sdk.service.e.ad adVar) {
        try {
            if (adVar.dT()) {
                com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Backlogging user session request failure");
                com.freshchat.consumer.sdk.j.aa.c(getContext(), new com.freshchat.consumer.sdk.service.a.a(3));
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.ad adVar) {
        if (!com.freshchat.consumer.sdk.j.w.ay(getContext())) {
            return false;
        }
        if (dw().bl()) {
            return true;
        }
        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", com.freshchat.consumer.sdk.b.c.USER_NOT_REGISTERED_ACTIVITY_NOT_SENT.toString());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.ad adVar) {
        Context context = getContext();
        boolean z = true;
        try {
            try {
            } catch (DeletedException e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            } catch (Exception e2) {
                try {
                    com.freshchat.consumer.sdk.j.q.a(e2);
                } catch (Throwable th) {
                    th = th;
                    if (z) {
                        c(adVar);
                    }
                    throw th;
                }
            }
            if (a(adVar)) {
                if (al.aS(getContext()) ? new com.freshchat.consumer.sdk.e.a(context).cV() : false) {
                    com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Registered user session");
                }
                c(adVar);
            }
            return new com.freshchat.consumer.sdk.service.e.h(true);
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (z) {
            }
            throw th;
        }
    }
}
