package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.beans.MarketingMessageStatus;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class x extends a<com.freshchat.consumer.sdk.service.e.aa, com.freshchat.consumer.sdk.service.e.k> {
    private void c(com.freshchat.consumer.sdk.service.e.aa aaVar) {
        try {
            com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Failed to update marketing message status. Backlogging");
            MarketingMessageStatus dS = aaVar.dS();
            String json = new com.freshchat.consumer.sdk.j.ab().toJson(dS);
            HashMap hashMap = new HashMap();
            hashMap.put("fc_marketing_metrics", json);
            com.freshchat.consumer.sdk.j.aa.c(getContext(), new com.freshchat.consumer.sdk.service.a.a(6, String.valueOf(dS.getMarketingId())).b(hashMap));
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.aa aaVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.freshchat.consumer.sdk.service.e.k, com.freshchat.consumer.sdk.service.e.h] */
    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.aa aaVar) {
        boolean z;
        boolean z2 = false;
        try {
            if (!a(aaVar)) {
                return new com.freshchat.consumer.sdk.service.e.h(false);
            }
            try {
                MarketingMessageStatus dS = aaVar.dS();
                new com.freshchat.consumer.sdk.e.a(getContext()).a(String.valueOf(dS.getMarketingId()), String.valueOf(dS.getDelivered()), String.valueOf(dS.getClicked()), String.valueOf(dS.getSeen()));
                z = true;
                try {
                    com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Marketing message status updated => " + dS);
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(aaVar);
                    aaVar = new com.freshchat.consumer.sdk.service.e.h(z2);
                    return aaVar;
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            } catch (Throwable th) {
                th = th;
                if (!z2) {
                    c(aaVar);
                }
                throw th;
            }
            aaVar = new com.freshchat.consumer.sdk.service.e.h(z2);
            return aaVar;
        } catch (Throwable th2) {
            th = th2;
            z2 = z;
        }
    }
}
