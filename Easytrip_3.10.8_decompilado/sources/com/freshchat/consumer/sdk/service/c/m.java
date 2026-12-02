package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.exception.DeletedException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class m extends a<com.freshchat.consumer.sdk.service.e.n, com.freshchat.consumer.sdk.service.e.k> {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r2 == false) goto L14;
     */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.n nVar) {
        boolean z = false;
        if (!b(nVar)) {
            return new com.freshchat.consumer.sdk.service.e.h(false);
        }
        Context context = getContext();
        try {
            try {
                try {
                    String dJ = nVar.dJ();
                    String categoryId = nVar.getCategoryId();
                    if (nVar.dK() != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(nVar.dK().toString().toLowerCase(), 1);
                        z = new com.freshchat.consumer.sdk.e.a(getContext()).a(categoryId, dJ, jSONObject);
                        if (z) {
                            new com.freshchat.consumer.sdk.b.j(context).a(dJ, nVar.dK());
                        }
                    }
                } catch (DeletedException e) {
                    com.freshchat.consumer.sdk.j.q.a(e);
                }
            } catch (JSONException e2) {
                com.freshchat.consumer.sdk.j.q.a(e2);
                if (z) {
                    return new com.freshchat.consumer.sdk.service.e.h(z);
                }
                return new com.freshchat.consumer.sdk.service.e.h(z);
            } catch (Exception e3) {
                com.freshchat.consumer.sdk.j.q.a(e3);
                if (z) {
                    return new com.freshchat.consumer.sdk.service.e.h(z);
                }
                return new com.freshchat.consumer.sdk.service.e.h(z);
            }
        } finally {
            if (z) {
                com.freshchat.consumer.sdk.b.a.b(context, "com.freshchat.consumer.sdk.actions.ArticleVoted");
            } else {
                com.freshchat.consumer.sdk.b.a.c(context, "com.freshchat.consumer.sdk.actions.ArticleVoted");
            }
        }
    }

    protected boolean b(com.freshchat.consumer.sdk.service.e.n nVar) {
        return com.freshchat.consumer.sdk.j.w.ay(getContext()) && com.freshchat.consumer.sdk.j.w.az(getContext());
    }
}
