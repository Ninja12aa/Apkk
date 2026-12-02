package com.freshchat.consumer.sdk.service.a;

import android.content.Context;
import android.util.Log;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class f extends d {
    public static final String TAG = "com.freshchat.consumer.sdk.service.a.f";

    public f(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.freshchat.consumer.sdk.service.a.b
    public void ds() {
        a dt = dt();
        try {
            com.freshchat.consumer.sdk.c.g gVar = new com.freshchat.consumer.sdk.c.g(getContext());
            final String dr = dt.dr();
            Message X = gVar.X(dr);
            if (X == null) {
                Log.e(TAG, "Failed to retry the message!!!");
            } else {
                com.freshchat.consumer.sdk.j.b.a(getContext(), X, new com.freshchat.consumer.sdk.service.a() { // from class: com.freshchat.consumer.sdk.service.a.f.1
                    @Override // com.freshchat.consumer.sdk.service.a
                    public void a(com.freshchat.consumer.sdk.service.e.k kVar) {
                        if (kVar != null) {
                            try {
                                if (kVar.isSuccess()) {
                                    if (ai.ck()) {
                                        ai.d(f.TAG, "******************");
                                        ai.d(f.TAG, "Upload message success on backlog " + dr + ". Removing entry");
                                        ai.d(f.TAG, "******************");
                                    }
                                    aa.l(f.this.getContext(), dr);
                                    return;
                                }
                            } catch (Exception e) {
                                q.a(e);
                                return;
                            }
                        }
                        if (ai.ck()) {
                            ai.d(f.TAG, "XXXXXXXXXXXXXXXXXX");
                            ai.d(f.TAG, "Could not upload message on backlog " + dr + ". Keeping the entry");
                            ai.d(f.TAG, "XXXXXXXXXXXXXXXXXX");
                        }
                    }
                });
            }
        } catch (Exception e) {
            ai.e(TAG, "Create message failed for backlog " + dt);
            q.a(e);
        }
    }
}
