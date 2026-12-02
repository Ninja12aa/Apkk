package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class bf implements View.OnClickListener {
    final /* synthetic */ FAQSearchActivity qL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bf(FAQSearchActivity fAQSearchActivity) {
        this.qL = fAQSearchActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((com.freshchat.consumer.sdk.k.w) this.qL.pe).jg();
    }
}
