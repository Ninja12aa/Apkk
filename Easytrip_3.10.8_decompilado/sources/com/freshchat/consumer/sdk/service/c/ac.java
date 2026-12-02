package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.JwtTokenStatus;
import com.freshchat.consumer.sdk.beans.UserEvent;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.by;
import java.util.Map;

/* loaded from: classes3.dex */
public class ac extends a<com.freshchat.consumer.sdk.service.e.ac, com.freshchat.consumer.sdk.service.e.k> {
    protected boolean a(com.freshchat.consumer.sdk.service.e.ac acVar) {
        if (com.freshchat.consumer.sdk.j.w.ay(getContext())) {
            return ((com.freshchat.consumer.sdk.j.o.bB(getContext()) && com.freshchat.consumer.sdk.j.o.bz(getContext()) != JwtTokenStatus.TOKEN_VALID) || com.freshchat.consumer.sdk.j.k.c(acVar.gM()) || as.isEmpty(acVar.bj())) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        if (r2 != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.ac acVar) {
        by gN = by.gN();
        Map<String, UserEvent> gM = acVar.gM();
        boolean z = true;
        boolean z2 = false;
        try {
            try {
                try {
                    if (!a(acVar)) {
                        z = false;
                    } else if (al.aS(getContext())) {
                        boolean isSuccess = new com.freshchat.consumer.sdk.e.a(getContext()).h(new com.freshchat.consumer.sdk.j.ab().toJson(gM.values()), acVar.bj()).isSuccess();
                        z = !isSuccess;
                        z2 = isSuccess;
                    }
                    gN.a(getContext(), gM.keySet(), z2);
                } catch (Exception e) {
                    com.freshchat.consumer.sdk.j.q.a(e);
                    gN.a(getContext(), gM.keySet(), false);
                    gN.bQ(getContext());
                    return new com.freshchat.consumer.sdk.service.e.h(z2);
                }
            } catch (DeletedException e2) {
                com.freshchat.consumer.sdk.j.q.a(e2);
                gN.a(getContext(), gM.keySet(), false);
                gN.bQ(getContext());
                return new com.freshchat.consumer.sdk.service.e.h(z2);
            } catch (Throwable th) {
                th = th;
                z = false;
                gN.a(getContext(), gM.keySet(), false);
                if (z) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            gN.a(getContext(), gM.keySet(), false);
            if (z) {
                gN.bQ(getContext());
            }
            throw th;
        }
    }
}
