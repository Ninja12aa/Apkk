package com.freshchat.consumer.sdk.activity;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ab implements Runnable {
    final /* synthetic */ ArticleDetailActivity F;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ab(ArticleDetailActivity articleDetailActivity) {
        this.F = articleDetailActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        cVar = this.F.k;
        cVar.scrollBy(0, 1);
    }
}
