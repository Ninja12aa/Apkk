package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class bc implements View.OnFocusChangeListener {
    final /* synthetic */ FAQSearchActivity qL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bc(FAQSearchActivity fAQSearchActivity) {
        this.qL = fAQSearchActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        this.qL.rE = z;
        if (((com.freshchat.consumer.sdk.k.w) this.qL.pe).jK()) {
            FAQSearchActivity fAQSearchActivity = this.qL;
            fAQSearchActivity.bv(fAQSearchActivity.hV());
        }
    }
}
