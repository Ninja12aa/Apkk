package com.freshchat.consumer.sdk.activity;

import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.activity.ConversationDetailActivity;
import com.freshchat.consumer.sdk.j.cq;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class r extends cq {
    final /* synthetic */ ConversationDetailActivity.AnonymousClass6 cY;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ConversationDetailActivity.AnonymousClass6 anonymousClass6, RecyclerView.Adapter adapter) {
        super(adapter);
        this.cY = anonymousClass6;
    }

    @Override // com.freshchat.consumer.sdk.j.cq
    public void ht() {
        RecyclerView recyclerView;
        recyclerView = ConversationDetailActivity.this.aB;
        recyclerView.scrollToPosition(ConversationDetailActivity.this.aM.size() - 1);
    }
}
