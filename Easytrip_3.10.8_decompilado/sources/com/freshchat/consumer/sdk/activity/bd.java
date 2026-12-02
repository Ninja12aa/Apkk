package com.freshchat.consumer.sdk.activity;

import androidx.appcompat.widget.SearchView;

/* loaded from: classes3.dex */
class bd implements SearchView.OnQueryTextListener {
    final /* synthetic */ FAQSearchActivity qL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bd(FAQSearchActivity fAQSearchActivity) {
        this.qL = fAQSearchActivity;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextChange(String str) {
        if (this.qL.dH()) {
            this.qL.onUserInteraction();
        }
        ((com.freshchat.consumer.sdk.k.w) this.qL.pe).bC(str);
        this.qL.bw(str);
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextSubmit(String str) {
        return true;
    }
}
