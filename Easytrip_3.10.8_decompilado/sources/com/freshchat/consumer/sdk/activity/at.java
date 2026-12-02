package com.freshchat.consumer.sdk.activity;

/* loaded from: classes3.dex */
class at implements Runnable {
    final /* synthetic */ as pJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public at(as asVar) {
        this.pJ = asVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.pJ.pI.pH;
        cVar.scrollTo(0, 1);
    }
}
