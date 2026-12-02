package com.freshchat.consumer.sdk.a;

import android.view.View;
import com.freshchat.consumer.sdk.a.s;

/* loaded from: classes3.dex */
class u implements View.OnClickListener {
    final /* synthetic */ int ck;
    final /* synthetic */ s qT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(s sVar, int i) {
        this.qT = sVar;
        this.ck = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s.b bVar;
        bVar = this.qT.qR;
        bVar.d(view, this.ck);
    }
}
