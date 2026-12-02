package com.freshchat.consumer.sdk.activity;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class au implements Runnable {
    final /* synthetic */ FAQDetailsActivity pI;

    /* JADX INFO: Access modifiers changed from: package-private */
    public au(FAQDetailsActivity fAQDetailsActivity) {
        this.pI = fAQDetailsActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.pI.pH;
        cVar.scrollBy(0, 1);
    }
}
