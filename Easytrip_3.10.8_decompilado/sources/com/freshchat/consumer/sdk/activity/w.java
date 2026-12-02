package com.freshchat.consumer.sdk.activity;

/* loaded from: classes3.dex */
class w implements Runnable {
    final /* synthetic */ v G;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(v vVar) {
        this.G = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.G.F.k;
        cVar.scrollTo(0, 1);
    }
}
