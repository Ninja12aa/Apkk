package com.freshchat.consumer.sdk.ui;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class a implements Runnable {
    final /* synthetic */ CarouselCardView nP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(CarouselCardView carouselCardView) {
        this.nP = carouselCardView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.nP.hm();
    }
}
