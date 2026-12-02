package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class am implements View.OnClickListener {
    final /* synthetic */ FAQCategoriesActivity pv;

    /* JADX INFO: Access modifiers changed from: package-private */
    public am(FAQCategoriesActivity fAQCategoriesActivity) {
        this.pv = fAQCategoriesActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((com.freshchat.consumer.sdk.k.t) this.pv.pe).jg();
    }
}
