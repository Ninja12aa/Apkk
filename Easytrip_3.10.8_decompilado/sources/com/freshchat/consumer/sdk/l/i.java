package com.freshchat.consumer.sdk.l;

import com.freshchat.consumer.sdk.l.c;

/* loaded from: classes3.dex */
class i implements Runnable {
    final /* synthetic */ c.b pD;
    final /* synthetic */ c pz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(c cVar, c.b bVar) {
        this.pz = cVar;
        this.pD = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.pD.hu();
    }
}
