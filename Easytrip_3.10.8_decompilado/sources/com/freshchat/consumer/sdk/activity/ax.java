package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.a.s;

/* loaded from: classes3.dex */
class ax implements s.b {
    final /* synthetic */ FAQListActivity qn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ax(FAQListActivity fAQListActivity) {
        this.qn = fAQListActivity;
    }

    @Override // com.freshchat.consumer.sdk.a.s.b
    public void d(View view, int i) {
        this.qn.V(i);
    }
}
