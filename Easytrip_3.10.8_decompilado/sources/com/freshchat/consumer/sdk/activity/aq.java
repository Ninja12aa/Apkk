package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class aq implements View.OnClickListener {
    final /* synthetic */ FAQDetailsActivity pI;

    /* JADX INFO: Access modifiers changed from: package-private */
    public aq(FAQDetailsActivity fAQDetailsActivity) {
        this.pI = fAQDetailsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (((com.freshchat.consumer.sdk.k.u) this.pI.pe).jD()) {
            this.pI.finish();
        } else {
            ((com.freshchat.consumer.sdk.k.u) this.pI.pe).jg();
        }
    }
}
