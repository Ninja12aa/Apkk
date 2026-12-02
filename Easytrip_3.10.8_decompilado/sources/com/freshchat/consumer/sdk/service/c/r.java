package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.beans.CsatResponse;
import com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.service.e.d;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class r extends a<com.freshchat.consumer.sdk.service.e.t, com.freshchat.consumer.sdk.service.e.k> {
    private void b(CsatResponseRequest csatResponseRequest) {
        try {
            CsatResponse csatResponse = csatResponseRequest.getCsatResponse();
            if (csatResponse != null && csatResponse.getConversationId() != 0) {
                String json = new com.freshchat.consumer.sdk.j.ab().toJson(csatResponseRequest);
                HashMap hashMap = new HashMap();
                hashMap.put("fc_csat_response", json);
                com.freshchat.consumer.sdk.j.aa.c(getContext(), new com.freshchat.consumer.sdk.service.a.a(9, "csat_" + Long.toString(csatResponse.getConversationId())).b(hashMap));
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    protected boolean a(com.freshchat.consumer.sdk.service.e.t tVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.freshchat.consumer.sdk.e.a] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.freshchat.consumer.sdk.service.c.r] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.freshchat.consumer.sdk.service.e.k, com.freshchat.consumer.sdk.service.e.h] */
    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.t tVar) {
        Exception e;
        boolean z;
        long conversationId;
        ?? r1 = 0;
        r1 = 0;
        Exception exc = null;
        r1 = 0;
        if (!a(tVar)) {
            return new com.freshchat.consumer.sdk.service.e.h(false);
        }
        ?? dN = tVar.dN();
        CsatResponse csatResponse = dN.getCsatResponse();
        if (csatResponse != null) {
            try {
                if (csatResponse.getConversationId() != 0) {
                    try {
                        conversationId = csatResponse.getConversationId();
                        z = new com.freshchat.consumer.sdk.e.a(getContext()).a(dN, Long.toString(conversationId), Long.toString(csatResponse.getCsatId()));
                    } catch (DeletedException e2) {
                        e = e2;
                        z = false;
                    } catch (Exception e3) {
                        e = e3;
                        z = false;
                    }
                    if (z) {
                        try {
                            new com.freshchat.consumer.sdk.c.e(getContext()).t(conversationId);
                            com.freshchat.consumer.sdk.j.b.a(getContext(), 15, d.a.IMMEDIATE);
                        } catch (DeletedException e4) {
                            e = e4;
                            com.freshchat.consumer.sdk.j.q.a(e);
                            dN = new com.freshchat.consumer.sdk.service.e.h(z);
                            return dN;
                        } catch (Exception e5) {
                            e = e5;
                            try {
                                com.freshchat.consumer.sdk.j.q.a(e);
                                exc = e;
                                b(dN);
                                r1 = exc;
                                dN = new com.freshchat.consumer.sdk.service.e.h(z);
                                return dN;
                            } catch (Throwable th) {
                                th = th;
                                r1 = 1;
                                if (r1 != 0) {
                                    b(dN);
                                }
                                throw th;
                            }
                        }
                        dN = new com.freshchat.consumer.sdk.service.e.h(z);
                        return dN;
                    }
                    b(dN);
                    r1 = exc;
                    dN = new com.freshchat.consumer.sdk.service.e.h(z);
                    return dN;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return new com.freshchat.consumer.sdk.service.e.h(false);
    }
}
