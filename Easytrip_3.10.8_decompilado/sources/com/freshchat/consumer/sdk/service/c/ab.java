package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.am;

/* loaded from: classes3.dex */
public class ab extends b<com.freshchat.consumer.sdk.service.e.ae, com.freshchat.consumer.sdk.service.e.h> {
    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.freshchat.consumer.sdk.service.e.h b(com.freshchat.consumer.sdk.service.e.ae aeVar) {
        com.freshchat.consumer.sdk.b.e dw = dw();
        boolean z = false;
        try {
            if (dw.ce() > 0) {
                if (am.aV(getContext())) {
                    z = new com.freshchat.consumer.sdk.e.a(getContext()).q(dw.ce());
                }
                dw.cf();
            }
        } catch (DeletedException | Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        return new com.freshchat.consumer.sdk.service.e.h(z);
    }
}
