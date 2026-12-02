package com.freshchat.consumer.sdk.activity;

import android.view.MenuItem;
import androidx.appcompat.widget.SearchView;
import androidx.core.view.MenuItemCompat;
import com.freshchat.consumer.sdk.service.d.b;

/* loaded from: classes3.dex */
class ad implements MenuItemCompat.OnActionExpandListener {
    final /* synthetic */ ArticleListActivity ae;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ad(ArticleListActivity articleListActivity) {
        this.ae = articleListActivity;
    }

    @Override // androidx.core.view.MenuItemCompat.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        boolean z;
        this.ae.J = false;
        this.ae.U = true;
        z = this.ae.V;
        if (z) {
            this.ae.e(" ");
            this.ae.finish();
        }
        this.ae.w();
        this.ae.y();
        this.ae.aJ();
        return true;
    }

    @Override // androidx.core.view.MenuItemCompat.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        boolean z;
        SearchView searchView;
        SearchView searchView2;
        this.ae.J = true;
        z = this.ae.U;
        if (z && (MenuItemCompat.getActionView(menuItem) instanceof SearchView)) {
            this.ae.O = (SearchView) MenuItemCompat.getActionView(menuItem);
            searchView = this.ae.O;
            searchView.setQuery(" ", true);
            searchView2 = this.ae.O;
            searchView2.performClick();
        }
        this.ae.bL();
        this.ae.y();
        this.ae.aJ();
        new com.freshchat.consumer.sdk.service.d.b(this.ae.getApplicationContext(), b.a.faq_search_launch).g("source", "article_list").dB();
        return true;
    }
}
