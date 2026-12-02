package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class aw implements View.OnClickListener {
    final /* synthetic */ FAQListActivity qn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public aw(FAQListActivity fAQListActivity) {
        this.qn = fAQListActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((com.freshchat.consumer.sdk.k.v) this.qn.pe).jg();
    }
}
