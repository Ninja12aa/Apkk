package com.freshchat.consumer.sdk.activity;

/* loaded from: classes3.dex */
class bj implements Runnable {
    final /* synthetic */ bi jm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bj(bi biVar) {
        this.jm = biVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.jm.jk.pH;
        cVar.scrollTo(0, 1);
    }
}
