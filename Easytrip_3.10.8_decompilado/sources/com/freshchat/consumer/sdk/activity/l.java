package com.freshchat.consumer.sdk.activity;

import android.widget.TextView;

/* loaded from: classes3.dex */
class l implements Runnable {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ String jw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(ConversationDetailActivity conversationDetailActivity, String str) {
        this.be = conversationDetailActivity;
        this.jw = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        textView = this.be.aI;
        if (textView != null) {
            textView2 = this.be.aI;
            if (textView2.getVisibility() == 0) {
                textView3 = this.be.aI;
                textView3.setText(this.jw);
            }
        }
    }
}
