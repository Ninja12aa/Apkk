package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.as;

/* loaded from: classes3.dex */
public class s extends a<com.freshchat.consumer.sdk.service.e.u, com.freshchat.consumer.sdk.service.e.k> {
    protected boolean a(com.freshchat.consumer.sdk.service.e.u uVar) {
        if (!com.freshchat.consumer.sdk.j.w.ay(getContext())) {
            return false;
        }
        boolean bl = dw().bl();
        long currentTimeMillis = System.currentTimeMillis();
        if (bl) {
            String cc = dw().cc();
            if (as.isEmpty(cc)) {
                return true;
            }
            long parseLong = Long.parseLong(cc);
            return currentTimeMillis > parseLong && com.freshchat.consumer.sdk.j.n.c(parseLong, currentTimeMillis);
        }
        String gP = dw().gP();
        if (as.isEmpty(gP)) {
            return true;
        }
        long parseLong2 = Long.parseLong(gP);
        return currentTimeMillis > parseLong2 && com.freshchat.consumer.sdk.j.n.e(parseLong2, currentTimeMillis);
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.u uVar) {
        boolean z;
        if (a(uVar)) {
            try {
                if (new com.freshchat.consumer.sdk.e.a(getContext()).cX()) {
                    com.freshchat.consumer.sdk.b.e dw = dw();
                    if (dw.bl()) {
                        dw.cd();
                    } else {
                        dw.gQ();
                    }
                }
            } catch (DeletedException | Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            z = true;
        } else {
            z = false;
        }
        return new com.freshchat.consumer.sdk.service.e.h(z);
    }
}
