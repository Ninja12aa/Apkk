package com.freshchat.consumer.sdk.a;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.freshchat.consumer.sdk.a.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class h implements Runnable {
    final /* synthetic */ d ot;
    final /* synthetic */ View pW;
    final /* synthetic */ d.e pX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(d dVar, View view, d.e eVar) {
        this.ot = dVar;
        this.pW = view;
        this.pX = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        int i;
        int i2;
        this.ot.pV = this.pW.getWidth();
        context = this.ot.context;
        RelativeLayout bc = this.pX.bc();
        i = this.ot.cK;
        i2 = this.ot.pV;
        com.freshchat.consumer.sdk.b.i.a(context, bc, 0, i - i2);
    }
}
