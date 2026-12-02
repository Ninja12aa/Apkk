package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* loaded from: classes3.dex */
class aa implements View.OnClickListener {
    final /* synthetic */ ArticleDetailActivity F;

    /* JADX INFO: Access modifiers changed from: package-private */
    public aa(ArticleDetailActivity articleDetailActivity) {
        this.F = articleDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        com.freshchat.consumer.sdk.j.v r;
        z = this.F.y;
        if (z) {
            this.F.finish();
        } else {
            r = this.F.r();
            r.aE();
        }
        this.F.l();
    }
}
