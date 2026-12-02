package com.freshchat.consumer.sdk.l;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.reqres.AgentAvailabilityResponse;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.j.be;
import com.freshchat.consumer.sdk.j.w;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class c extends com.freshchat.consumer.sdk.l.b {

    /* loaded from: classes3.dex */
    public interface a {
        void a(AgentAvailabilityResponse agentAvailabilityResponse);

        void hU();
    }

    /* loaded from: classes3.dex */
    public interface b {
        void hu();

        void o(Message message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        a(new i(this, bVar));
    }

    public void a(Context context, long j, b bVar) {
        if (bVar == null) {
            return;
        }
        if (j <= 0) {
            a(bVar);
        } else {
            be.eC().gx().execute(new g(this, new WeakReference(context), bVar, j));
        }
    }

    public void a(Context context, String str, a aVar) {
        if (w.ay(context) && str != null && al.aS(context)) {
            be.eC().gZ().execute(new d(this, context, str, aVar));
        } else {
            aVar.hU();
        }
    }
}
