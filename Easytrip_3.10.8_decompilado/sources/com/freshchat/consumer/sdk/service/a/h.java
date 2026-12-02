package com.freshchat.consumer.sdk.service.a;

import android.content.Context;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.service.e.v;

/* loaded from: classes3.dex */
public class h extends d {
    public h(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.freshchat.consumer.sdk.service.a.b
    public void ds() {
        v vVar = new v();
        final String dr = dt().dr();
        vVar.t(dr);
        com.freshchat.consumer.sdk.service.d.d.c(getContext(), vVar, new com.freshchat.consumer.sdk.service.a() { // from class: com.freshchat.consumer.sdk.service.a.h.1
            @Override // com.freshchat.consumer.sdk.service.a
            public void a(com.freshchat.consumer.sdk.service.e.k kVar) {
                if (kVar == null || !kVar.isSuccess()) {
                    return;
                }
                aa.l(h.this.getContext(), dr);
            }
        });
    }
}
