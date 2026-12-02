package com.freshchat.consumer.sdk.a;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class r extends v {
    final /* synthetic */ q qP;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar, RecyclerView.Adapter adapter, com.freshchat.consumer.sdk.f.e eVar) {
        super(adapter, eVar);
        this.qP = qVar;
    }

    @Override // com.freshchat.consumer.sdk.a.v
    public int iH() {
        int itemCount;
        itemCount = super/*com.freshchat.consumer.sdk.a.b*/.getItemCount();
        return itemCount;
    }
}
