package com.freshchat.consumer.sdk.a;

import android.view.View;
import com.freshchat.consumer.sdk.a.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class k implements View.OnClickListener {
    final /* synthetic */ com.freshchat.consumer.sdk.k.q oA;
    final /* synthetic */ i.b oB;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(i.b bVar, com.freshchat.consumer.sdk.k.q qVar) {
        this.oB = bVar;
        this.oA = qVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i.a aVar;
        i.a aVar2;
        aVar = i.this.ox;
        if (aVar == null || this.oA.il() == null) {
            return;
        }
        aVar2 = i.this.ox;
        aVar2.a(this.oA.il());
    }
}
