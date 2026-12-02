package com.freshchat.consumer.sdk.a;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes3.dex */
class t extends v {
    final /* synthetic */ List qS;
    final /* synthetic */ s qT;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(s sVar, RecyclerView.Adapter adapter, com.freshchat.consumer.sdk.f.e eVar, List list) {
        super(adapter, eVar);
        this.qT = sVar;
        this.qS = list;
    }

    @Override // com.freshchat.consumer.sdk.a.v
    public int iH() {
        return com.freshchat.consumer.sdk.j.k.b(this.qS);
    }
}
