package com.freshchat.consumer.sdk.m;

/* loaded from: classes3.dex */
class e implements Runnable {
    final /* synthetic */ d oX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar) {
        this.oX = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f hB = this.oX.hB();
        if (hB != null) {
            hB.hS();
        }
    }
}
