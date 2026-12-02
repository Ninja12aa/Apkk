package com.freshchat.consumer.sdk.j;

import android.content.Context;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ca implements Runnable {
    final /* synthetic */ Context iI;
    final /* synthetic */ by mO;
    final /* synthetic */ boolean mP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ca(by byVar, boolean z, Context context) {
        this.mO = byVar;
        this.mP = z;
        this.iI = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map bO;
        if (this.mP) {
            bO = this.mO.bO(this.iI);
            this.mO.c(this.iI, com.freshchat.consumer.sdk.b.e.i(this.iI).bj(), bO);
        }
        this.mO.e(this.iI, true);
    }
}
