package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.as;

/* loaded from: classes3.dex */
public class v extends a<com.freshchat.consumer.sdk.service.e.y, com.freshchat.consumer.sdk.service.e.k> {
    private void dQ() {
        com.freshchat.consumer.sdk.service.a.a m = com.freshchat.consumer.sdk.service.a.c.m(getContext(), 4);
        if (m == null || !as.a(m.dr())) {
            return;
        }
        com.freshchat.consumer.sdk.j.aa.l(getContext(), m.dr());
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.y yVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext()) && com.freshchat.consumer.sdk.j.w.aA(getContext());
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.y yVar) {
        boolean z;
        boolean z2 = true;
        boolean z3 = false;
        try {
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                    z2 = false;
                    if (z2) {
                        com.freshchat.consumer.sdk.service.a.c.a(getContext(), yVar);
                    }
                    throw th;
                }
            } catch (DeletedException e) {
                e = e;
                z = false;
            } catch (Exception e2) {
                e = e2;
            }
            if (!a(yVar)) {
                com.freshchat.consumer.sdk.service.e.h hVar = new com.freshchat.consumer.sdk.service.e.h(false);
                com.freshchat.consumer.sdk.service.a.c.a(getContext(), yVar);
                return hVar;
            }
            com.freshchat.consumer.sdk.b.e dw = dw();
            String bj = dw.bj();
            com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Sending GCM device token for user " + bj);
            if (dw.bl() && !as.isEmpty(bj)) {
                z = new com.freshchat.consumer.sdk.e.a(getContext()).ad(dw.bP());
                if (z) {
                    try {
                        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Sent GCM device token successfully for user " + bj);
                        dQ();
                        z2 = false;
                    } catch (DeletedException e3) {
                        e = e3;
                        com.freshchat.consumer.sdk.j.q.a(e);
                        z3 = z;
                        return new com.freshchat.consumer.sdk.service.e.h(z3);
                    } catch (Exception e4) {
                        e = e4;
                        z3 = z;
                        com.freshchat.consumer.sdk.j.q.a(e);
                        com.freshchat.consumer.sdk.service.a.c.a(getContext(), yVar);
                        return new com.freshchat.consumer.sdk.service.e.h(z3);
                    }
                }
                z3 = z;
            }
            return new com.freshchat.consumer.sdk.service.e.h(z3);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
