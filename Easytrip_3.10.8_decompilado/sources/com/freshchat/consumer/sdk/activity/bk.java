package com.freshchat.consumer.sdk.activity;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class bk implements Runnable {
    final /* synthetic */ BotFaqDetailsActivity jk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bk(BotFaqDetailsActivity botFaqDetailsActivity) {
        this.jk = botFaqDetailsActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.jk.pH;
        cVar.scrollBy(0, 1);
    }
}
