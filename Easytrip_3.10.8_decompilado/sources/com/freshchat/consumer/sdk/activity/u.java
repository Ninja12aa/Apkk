package com.freshchat.consumer.sdk.activity;

import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.cj;

/* loaded from: classes3.dex */
class u implements cj.a {
    final /* synthetic */ ConversationDetailActivity be;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(ConversationDetailActivity conversationDetailActivity) {
        this.be = conversationDetailActivity;
    }

    @Override // com.freshchat.consumer.sdk.j.cj.a
    public void p(Message message) {
        this.be.lz.A(message);
        this.be.n(message);
    }

    @Override // com.freshchat.consumer.sdk.j.cj.a
    public void q(Message message) {
        this.be.a(this.be.lz.x(message));
    }
}
