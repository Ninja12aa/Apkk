package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import androidx.appcompat.widget.SearchView;
import java.util.List;

/* loaded from: classes3.dex */
class ag implements SearchView.OnQueryTextListener {
    final /* synthetic */ ArticleListActivity ae;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(ArticleListActivity articleListActivity) {
        this.ae = articleListActivity;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextChange(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        List list;
        str2 = this.ae.K;
        if (com.freshchat.consumer.sdk.j.as.a(str2)) {
            str4 = this.ae.K;
            if (str4.length() != 1 && com.freshchat.consumer.sdk.j.as.isEmpty(str)) {
                Context context = this.ae.getContext();
                str5 = this.ae.K;
                list = this.ae.W;
                com.freshchat.consumer.sdk.j.bg.a(context, str5, com.freshchat.consumer.sdk.j.k.b(list), false);
            }
        }
        if (this.ae.dH()) {
            this.ae.onUserInteraction();
        }
        this.ae.K = str;
        ArticleListActivity articleListActivity = this.ae;
        str3 = articleListActivity.K;
        articleListActivity.d(str3);
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextSubmit(String str) {
        this.ae.d(str);
        return true;
    }
}
