package com.freshchat.consumer.sdk.activity;

import java.util.ArrayList;

/* loaded from: classes3.dex */
class k implements Runnable {
    final /* synthetic */ ArrayList mu;
    final /* synthetic */ j mv;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(j jVar, ArrayList arrayList) {
        this.mv = jVar;
        this.mu = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mv.al.r().b(this.mu);
    }
}
