package com.freshchat.consumer.sdk.activity;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes3.dex */
class ae implements AdapterView.OnItemClickListener {
    final /* synthetic */ ArticleListActivity ae;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ae(ArticleListActivity articleListActivity) {
        this.ae = articleListActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.ae.a(j);
    }
}
