package com.freshchat.consumer.sdk.activity;

import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class d implements Runnable {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ View cV;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ConversationDetailActivity conversationDetailActivity, View view) {
        this.be = conversationDetailActivity;
        this.cV = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.cV;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.cV.setVisibility(0);
    }
}
