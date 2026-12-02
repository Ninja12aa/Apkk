package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.a.s;

/* loaded from: classes3.dex */
class ba implements s.b {
    final /* synthetic */ FAQSearchActivity qL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(FAQSearchActivity fAQSearchActivity) {
        this.qL = fAQSearchActivity;
    }

    @Override // com.freshchat.consumer.sdk.a.s.b
    public void d(View view, int i) {
        ((com.freshchat.consumer.sdk.k.w) this.qL.pe).C(true);
        this.qL.V(i);
    }
}
