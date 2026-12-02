package com.freshchat.consumer.sdk.m;

import android.view.View;

/* loaded from: classes3.dex */
class k implements Runnable {
    final /* synthetic */ View cV;
    final /* synthetic */ j pf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(j jVar, View view) {
        this.pf = jVar;
        this.cV = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        f hB = this.pf.hB();
        if (hB != null) {
            hB.R(this.cV.getMeasuredHeight());
        }
    }
}
