package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.freshchat.consumer.sdk.Freshchat;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.Article;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class ac implements LoaderManager.LoaderCallbacks<List<Article>> {
    final /* synthetic */ ArticleListActivity ae;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ac(ArticleListActivity articleListActivity) {
        this.ae = articleListActivity;
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onLoadFinished(Loader<List<Article>> loader, List<Article> list) {
        boolean z;
        List list2;
        List list3;
        z = this.ae.T;
        if (z && !((com.freshchat.consumer.sdk.g.b) loader).gE()) {
            int b = com.freshchat.consumer.sdk.j.k.b(list);
            if (b == 0) {
                this.ae.finish();
                com.freshchat.consumer.sdk.b.i.a(this.ae.getContext(), R.string.freshchat_faqs_reload_and_redirect);
                Freshchat.showFAQs(this.ae.getContext(), this.ae.g);
                return;
            } else if (b == 1 && list.get(0) != null) {
                this.ae.finish();
                this.ae.a(Long.parseLong(list.get(0).getId()));
                return;
            }
        }
        list2 = this.ae.W;
        list2.clear();
        list3 = this.ae.W;
        list3.addAll(list);
        this.ae.x();
        this.ae.bL();
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader<List<Article>> onCreateLoader(int i, Bundle bundle) {
        List list;
        List list2;
        List list3;
        List list4;
        boolean z;
        List list5;
        List list6;
        List list7;
        if (bundle != null) {
            if (bundle.containsKey("search_key") && com.freshchat.consumer.sdk.j.as.a(bundle.getString("search_key"))) {
                String string = bundle.getString("search_key");
                this.ae.A = "article_search";
                if (bundle.containsKey("category_ids")) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("category_ids");
                    Context applicationContext = this.ae.getApplicationContext();
                    list7 = this.ae.X;
                    return new com.freshchat.consumer.sdk.g.b(applicationContext, list7, null, stringArrayList, string, true);
                }
                z = this.ae.T;
                if (!z || !bundle.containsKey("FAQ_TAGS")) {
                    Context applicationContext2 = this.ae.getApplicationContext();
                    list5 = this.ae.X;
                    return new com.freshchat.consumer.sdk.g.b(applicationContext2, string, true, list5, true);
                }
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("FAQ_TAGS");
                Context applicationContext3 = this.ae.getApplicationContext();
                list6 = this.ae.X;
                return new com.freshchat.consumer.sdk.g.b(applicationContext3, list6, stringArrayList2, null, string, true);
            }
            if (bundle.containsKey("category_ids")) {
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList("category_ids");
                Context applicationContext4 = this.ae.getApplicationContext();
                list4 = this.ae.X;
                return new com.freshchat.consumer.sdk.g.b(applicationContext4, list4, null, stringArrayList3, "", false);
            }
            if (bundle.containsKey("FAQ_TAGS")) {
                this.ae.z();
                this.ae.eM = bundle.getStringArrayList("FAQ_TAGS");
                Context applicationContext5 = this.ae.getApplicationContext();
                list2 = this.ae.X;
                list3 = this.ae.eM;
                return new com.freshchat.consumer.sdk.g.b(applicationContext5, list2, list3, null, "", false);
            }
        }
        Context applicationContext6 = this.ae.getApplicationContext();
        list = this.ae.X;
        return new com.freshchat.consumer.sdk.g.b(applicationContext6, list);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<List<Article>> loader) {
        List list;
        com.freshchat.consumer.sdk.a.a aVar;
        list = this.ae.W;
        list.clear();
        aVar = this.ae.L;
        aVar.notifyDataSetChanged();
    }
}
