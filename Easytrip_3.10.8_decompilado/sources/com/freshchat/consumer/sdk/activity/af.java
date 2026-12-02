package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.service.d.b;

/* loaded from: classes3.dex */
class af implements View.OnClickListener {
    final /* synthetic */ ArticleListActivity ae;

    /* JADX INFO: Access modifiers changed from: package-private */
    public af(ArticleListActivity articleListActivity) {
        this.ae = articleListActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.freshchat.consumer.sdk.j.v r;
        r = this.ae.r();
        r.aE();
        new com.freshchat.consumer.sdk.service.d.b(this.ae.getApplicationContext(), b.a.channels_launch).g("source", "contact_us").dB();
    }
}
