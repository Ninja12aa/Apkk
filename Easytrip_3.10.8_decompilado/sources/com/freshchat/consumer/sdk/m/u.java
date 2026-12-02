package com.freshchat.consumer.sdk.m;

/* loaded from: classes3.dex */
class u implements Runnable {
    final /* synthetic */ t pp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(t tVar) {
        this.pp = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f hB = this.pp.hB();
        if (hB != null) {
            hB.hS();
        }
    }
}
