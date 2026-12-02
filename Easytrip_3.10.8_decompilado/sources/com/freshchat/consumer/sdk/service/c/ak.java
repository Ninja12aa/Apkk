package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.service.e.ap;

/* loaded from: classes3.dex */
public class ak extends a<ap, com.freshchat.consumer.sdk.service.e.k> {
    protected boolean a(ap apVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext());
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(ap apVar) {
        com.freshchat.consumer.sdk.service.e.h hVar = new com.freshchat.consumer.sdk.service.e.h(true);
        boolean z = false;
        if (!a(apVar)) {
            hVar.setSuccess(false);
            return hVar;
        }
        if (!al.aS(getContext())) {
            hVar.setSuccess(false);
            return hVar;
        }
        try {
            z = new com.freshchat.consumer.sdk.e.a(getContext()).a(apVar.dn(), apVar.fo(), apVar.getReferenceId());
        } catch (DeletedException e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        hVar.setSuccess(z);
        return hVar;
    }
}
