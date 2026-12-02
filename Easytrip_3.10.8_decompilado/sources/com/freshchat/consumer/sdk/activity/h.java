package com.freshchat.consumer.sdk.activity;

import android.widget.ProgressBar;

/* loaded from: classes3.dex */
class h implements Runnable {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ int ju;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ConversationDetailActivity conversationDetailActivity, int i) {
        this.be = conversationDetailActivity;
        this.ju = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        progressBar = this.be.aH;
        if (progressBar != null) {
            progressBar2 = this.be.aH;
            if (progressBar2.getVisibility() == 0) {
                progressBar3 = this.be.aH;
                progressBar3.setMax(this.ju);
            }
        }
    }
}
