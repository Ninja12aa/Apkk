package com.freshchat.consumer.sdk.activity;

import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes3.dex */
class ap extends GridLayoutManager.SpanSizeLookup {
    final /* synthetic */ int pG;
    final /* synthetic */ FAQCategoriesActivity pv;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ap(FAQCategoriesActivity fAQCategoriesActivity, int i) {
        this.pv = fAQCategoriesActivity;
        this.pG = i;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public int getSpanSize(int i) {
        if (i < com.freshchat.consumer.sdk.j.k.b(((com.freshchat.consumer.sdk.k.t) this.pv.pe).jt())) {
            return 1;
        }
        return this.pG;
    }
}
