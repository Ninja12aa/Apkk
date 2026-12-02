package com.freshchat.consumer.sdk.m;

import android.view.View;

/* loaded from: classes3.dex */
class q implements View.OnClickListener {
    final /* synthetic */ n pl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(n nVar) {
        this.pl = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f hB = this.pl.hB();
        if (hB != null) {
            hB.hM();
        }
    }
}
