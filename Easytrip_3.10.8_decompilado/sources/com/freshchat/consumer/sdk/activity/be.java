package com.freshchat.consumer.sdk.activity;

import android.view.MenuItem;

/* loaded from: classes3.dex */
class be implements MenuItem.OnActionExpandListener {
    final /* synthetic */ FAQSearchActivity qL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public be(FAQSearchActivity fAQSearchActivity) {
        this.qL = fAQSearchActivity;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        this.qL.finish();
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        return true;
    }
}
