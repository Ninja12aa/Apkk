package com.freshchat.consumer.sdk.l;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.l.c;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class g implements Runnable {
    final /* synthetic */ long fk;
    final /* synthetic */ WeakReference pC;
    final /* synthetic */ c.b pD;
    final /* synthetic */ c pz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(c cVar, WeakReference weakReference, c.b bVar, long j) {
        this.pz = cVar;
        this.pC = weakReference;
        this.pD = bVar;
        this.fk = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = (Context) this.pC.get();
        if (context == null) {
            this.pz.a(this.pD);
            return;
        }
        Message B = new com.freshchat.consumer.sdk.c.g(context).B(this.fk);
        if (B == null) {
            this.pz.a(this.pD);
        } else {
            this.pz.a(new h(this, B));
        }
    }
}
