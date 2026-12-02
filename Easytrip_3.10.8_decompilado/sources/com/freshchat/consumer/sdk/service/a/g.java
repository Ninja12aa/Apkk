package com.freshchat.consumer.sdk.service.a;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.q;
import com.freshchat.consumer.sdk.service.e.t;

/* loaded from: classes3.dex */
public class g extends d {
    public static final String TAG = "com.freshchat.consumer.sdk.service.a.g";

    public g(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.freshchat.consumer.sdk.service.a.b
    public void ds() {
        try {
            a dt = dt();
            CsatResponseRequest csatResponseRequest = (CsatResponseRequest) ch().fromJson(dt.getMeta().get("fc_csat_response"), CsatResponseRequest.class);
            final String dr = dt.dr();
            t tVar = new t();
            tVar.a(csatResponseRequest);
            com.freshchat.consumer.sdk.service.d.d.c(getContext(), tVar, new com.freshchat.consumer.sdk.service.a() { // from class: com.freshchat.consumer.sdk.service.a.g.1
                @Override // com.freshchat.consumer.sdk.service.a
                public void a(com.freshchat.consumer.sdk.service.e.k kVar) {
                    if (kVar != null) {
                        try {
                            if (kVar.isSuccess()) {
                                ai.d(g.TAG, "Csat upload success on backlog " + dr + ". Removing entry");
                                aa.l(g.this.getContext(), dr);
                            }
                        } catch (Exception e) {
                            q.a(e);
                            return;
                        }
                    }
                    ai.d(g.TAG, "Could not upload csat on backlog " + dr + ". Keeping the entry");
                }
            });
        } catch (Exception unused) {
        }
    }
}
