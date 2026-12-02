package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.j.as;

/* loaded from: classes3.dex */
public class t extends a<com.freshchat.consumer.sdk.service.e.v, com.freshchat.consumer.sdk.service.e.k> {
    private void aY(String str) {
        com.freshchat.consumer.sdk.j.aa.c(getContext(), new com.freshchat.consumer.sdk.service.a.a(11, str));
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.v vVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        return new com.freshchat.consumer.sdk.service.e.h(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r2 != false) goto L21;
     */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.v vVar) {
        boolean z = false;
        try {
            if (!a(vVar)) {
                return new com.freshchat.consumer.sdk.service.e.h(false);
            }
            try {
                com.freshchat.consumer.sdk.b.e dw = dw();
                String bj = vVar.bj();
                String bj2 = dw.bj();
                if (as.a(bj) && !bj.equals(bj2) && (z = new com.freshchat.consumer.sdk.e.a(getContext()).ap(bj))) {
                    com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Successfully marked user as uninstalled " + vVar.bj());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        } finally {
            if (!z) {
                aY(vVar.bj());
            }
        }
    }
}
